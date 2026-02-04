# Zadatak ORM: Osoba - Ugovor - Tvrtka

**Tekst zadatka:**  
Kreirati novi Java projekt koji će koristiti radne okvire Hibernate i JPA i implementirati primjer veze `M:N` s entitetima `Tvrtka` (engl. Company) , `Osoba` (engl. Person) i `Ugovor` (engl. Contract).
- Klasa `Person` mora sadržavati identifikator `Long id` i naziv `String name` te `Set` objekata klase `Contract` te anotacije `@ManyToMany` i `@JoinTable`.
- Klasa `Company` mora sadržavati identifikator `Long id` i naziv `String name` i `Set` objekata klase `Contract` kojem pripada ta kompanija označen s anotacijama `@ManyToMany` i `@JoinTable`.
- Klasa `Contract` mora sadržavati identifikator `Long id`, varijablu `LocalDate` koji označava datum početka ugovora, cjelobrojnu vrijednost koja označava trajanje ugovora, `BigDecimal` vrijednost koja predstavlja iznos plaće te `Set osoba` i `Set kompanija` označenih s `@ManyToMany` anotacijama.
- Kreirati i glavnu klasu koja kreira nekoliko entiteta, ažurira jedan od njih i obriše jedan od njih.

**Rješenje:**  
U predloženom rješenju kako je zadano specifikacijom implementirano je:
- entiteti `Person`, `Company` i `Contract`
- u odnosu `Person` <--> `Contract` relacija `M:N`
- u odnosu `Company` <--> `Contract` relacija `M:N`

> NAPOMENA:
>
> Zadatak ne provjerava sposobnost modeliranja podataka, već znanje implementacije JPA u Java projekt prema zadanoj specifikaciji.  
> Ako možete, zanemarite semantički apsurd u predloženom rješenju gdje jedan ugovor povezuje vise osoba sa vise tvrtki, te se na taj naćin gubi semantika ugovora kao bilateralnog sporazuma.   
> On u ovom primjeru predočava ograničenja predloženog modela, a u slućaju potrebe za modeliranjem podataka predlažem sljedeću specifikaciju:
> - entiteti `Person` i `Company` sa odnosom `M:N`
> - veza između entiteta `Person` i `Company` pretvorena u entitet (tj. veznu tablicu) `Contract` sa dodatnim atributima
> - u odnosu `Person` <--> `Contract` relacija `1:N`
> - u odnosu `Contract` <--> `Company` relacija `N:1`