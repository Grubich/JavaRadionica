# Zadatak 0 – Biblioteka (uvodni)

Napraviti javnu klasu **KnjigaException** u paketu **biblioteka.izuzeci** koja predstavlja **neproveravani** izuzetak i ima javni konstruktor koji kao parametar prima tekst izuzetka i prosleđuje ga konstruktoru nadklase. **(1p)**

Napraviti javni nabrojivi tip **Zanr** u paketu **biblioteka** koji ima sledeće instance: **(1p)**
* ROMAN
* NAUKA
* POEZIJA

Napraviti javnu klasu **Knjiga** u paketu **biblioteka** koja može da se serijalizuje i ima **(2p)**:
* Privatne atribute **naslov**, **autor** (u formatu "IME PREZIME"), **zanr** (nabrojivi tip Zanr) i **godinaIzdanja** (ceo broj).
* Odgovarajuće javne get i set metode za ove atribute. Naslov ne sme biti null niti kraći od dva znaka. Autor ne sme biti null i mora sadržati blanko znak. Žanr ne sme biti null. Godina izdanja mora biti od 1450 do tekuće godine. U slučaju unosa nedozvoljenih vrednosti baciti izuzetak klase KnjigaException. **(5p)**
* Redefinisanu **equals** metodu klase Object koja vraća true ako su naslov i autor jednaki naslovu i autoru unetog objekta, a u suprotnom false. **(2p)**
* Redefinisanu **toString** metodu klase Object koja vraća String sa svim podacima o knjizi. **(1p)**

Napraviti javnu klasu **Biblioteka** u paketu **biblioteka** koja ima:
* Privatni atribut **knjige** koji predstavlja listu objekata klase Knjiga. Listu odmah inicijalizovati. **(1p)**
* Javnu metodu **dodaj** koja kao parametar prima objekat klase Knjiga i dodaje ga na kraj liste. Ako je uneta knjiga null ili ista knjiga već postoji u listi, baciti izuzetak klase KnjigaException. **(3p)**
* Javnu metodu **pronadjiPoAutoru** koja kao parametar prima autora i vraća listu svih knjiga tog autora. **(3p)**
* Javnu metodu **najstarija** koja vraća najstariju knjigu u biblioteci, ili null ako je biblioteka prazna. **(3p)**
* Javnu metodu **sacuvajUTxt** koja kao parametar prima naziv fajla i u taj tekstualni fajl upisuje sve knjige, svaku u poseban red, u formatu `<naslov>#<autor>#<godina>`. **(3p)**
* Javne metode **sacuvajBinarno** i **ucitajBinarno** koje kao parametar primaju naziv fajla. Prva serijalizuje celu listu u taj fajl, a druga je deserijalizuje iz fajla i postavlja kao novu vrednost atributa knjige. U slučaju greške obe metode bacaju izuzetak klase KnjigaException. **(4p)**

Napraviti javnu klasu **ProbaBiblioteka** u paketu **biblioteka.proba** koja u main metodi pravi jedan objekat klase Biblioteka i unosi tri knjige: "Na Drini cuprija" (Ivo Andric, roman, 1945), "Prokleta avlija" (Ivo Andric, roman, 1954) i "Seobe" (Milos Crnjanski, roman, 1929). Zatim pokušava da unese istu knjigu još jednom, kao i knjigu sa neispravnim podacima, i ispisuje poruke izuzetaka. Na kraju ispisuje sve knjige Ive Andrića i najstariju knjigu, čuva biblioteku u tekstualni i u binarni fajl i učitava je iz binarnog fajla. **(3p)**
