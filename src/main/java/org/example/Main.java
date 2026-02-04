//Kreirati novi Java projekt koji će koristiti radne okvire Hibernate i JPA i implementirati primjer veze „M:N” s entitetima „Tvrtka” (engl. Company) , „Osoba” (engl. Person) i „Ugovor” (engl. Contract).
//Klasa „Person” mora sadržavati identifikator „Long id” i naziv „String name” te Set objekata klase „Contract” te anotacije „@ManyToMany” i „@JoinTable”.
//Klasa „Company” mora sadržavati identifikator „Long id” i naziv „String name” i Set objekata klase „Contract” kojem pripada taj sastojak označen s anotacijama „@ManyToMany” i „@JoinColumn”.
//Klasa „Contract” mora sadržavati identifikator „Long id”, varijablu „LocalDate” koji označava datum početka ugovora, cjelobrojnu vrijednost koja označava trajanje ugovora, „BigDecimal” vrijednost koja predstavlja iznos plaće te Set osoba i Set kompanija označenih s „@ManyToMany” anotacijama.
//Kreirati i glavnu klasu koja kreira nekoliko entiteta, ažurira jedan od njih i obriše jedan od njih.

package org.example;


import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import org.example.model.Company;
import org.example.model.Contract;
import org.example.model.Person;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class Main {
    private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("zaposlenje");
    private static EntityManager em = emf.createEntityManager();

    public static void main(String[] args) {
        inicijalizacijaBaze();

        List<Person> osobe = em.createQuery("SELECT p FROM Person p", Person.class).getResultList();
        List<Company> tvrtke = em.createQuery("SELECT c FROM Company c", Company.class).getResultList();

//        System.out.printf(osobe.get(1).getName());

        sklopiUgovorORadu(osobe.get(1), tvrtke.get(2), LocalDate.now(), 6, new BigDecimal(1234));

        Person[] osobeZaSklapanjeUgovora = {osobe.get(0), osobe.get(4), osobe.get(2) };
        Company[] tvrtkeZaSklapanjeUgovora = {tvrtke.get(0), tvrtke.get(3)};
        sklopiUgovorORadu(osobeZaSklapanjeUgovora, tvrtkeZaSklapanjeUgovora, LocalDate.now(), 12, new BigDecimal(1000));

        promjeniTrajanjeUgovora(8, 1L);

        raskiniUgovorORadu(1L);

        em.close();
        emf.close();

    }

    private static void inicijalizacijaBaze() {
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        String[] osobe = {"Pero Peric", "Marko Markic", "Ivo Ivic", "Ana Anic", "Marta Martic"};
        for (String s : osobe) {
            em.persist(new Person(s));
        }

        String[] tvrtke = {"Dobra Tvrtka", "Bolja Tvrtka", "Najbolja Tvrtka", "Najgora Tvrtka"};
        for (String s : tvrtke) {
            em.persist(new Company(s));
        }

        tx.commit();
    }

    private static void sklopiUgovorORadu(Person osoba, Company tvrtka, LocalDate datumSklapanja, Integer trajanje, BigDecimal placa) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        Contract noviUgovor = new Contract(datumSklapanja, trajanje, placa);
        noviUgovor.companyContractConnection(tvrtka);
        noviUgovor.personContractConnection(osoba);
        em.persist(noviUgovor);

        System.out.printf("Uspjesno sklopljen ugovor izmedju zaposlenika %s i poslodavca %s.\r\n", osoba.getName(), tvrtka.getName());

        tx.commit();
    }

    private static void sklopiUgovorORadu(Person[] osobe, Company[] tvrtke, LocalDate datumSklapanja, Integer trajanje, BigDecimal placa) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        Contract noviUgovor = new Contract(datumSklapanja, trajanje, placa);
        for (Person person : osobe) {
            noviUgovor.personContractConnection(person);
        }
        for (Company company : tvrtke) {
            noviUgovor.companyContractConnection(company);
        }
        em.persist(noviUgovor);

        System.out.printf("Uspjesno sklopljen ugovor.\r\n");

        tx.commit();
    }

    private static void promjeniTrajanjeUgovora(Integer novaVrijednost, Long id) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        Contract ugovor = em.find(Contract.class, id);

        if (ugovor != null) {
            ugovor.setTrajanje(novaVrijednost);
            em.merge(ugovor);
            tx.commit();
            System.out.println("Uspjesno promjenjeno trajanje ugovora");
        } else {
            System.out.println("Neuspjesna promjena");
        }

    }

    private static void raskiniUgovorORadu(Long id) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        Contract ugovor = em.find(Contract.class, id);
        if (ugovor != null) {
            for (Company company : ugovor.getPoslodavci()) {
                ugovor.companyContractRemoveConnection(company);
                em.merge(company);
            }

            for (Person person : ugovor.getZaposlenici()) {
                ugovor.personContractRemoveConnection(person);
                em.merge(person);
            }

            em.remove(ugovor);

            tx.commit();

            System.out.println("Ugovor uspjesno raskinut");
        } else {
            System.out.println("Ugovor neuspjesno raskinut");
        }

    }
}