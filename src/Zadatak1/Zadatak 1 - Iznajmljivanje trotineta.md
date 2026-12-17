# Zadatak 1 – Iznajmljivanje trotineta

Napraviti javnu klasu **TrotinetException** u paketu **trotinet.izuzeci** koja predstavlja **proveravani** izuzetak i ima **(1p)**:
* Javni konstruktor koji kao parametar prima tekst izuzetka i poziva konstruktor nadklase prosleđujući mu taj tekst. **(1p)**

Napraviti javni nabrojivi tip **TipTrotineta** u paketu **trotinet** koji može da se serijalizuje i ima sledeće instance: **(2p)**
* GRADSKI
* TERENSKI
* SKLOPIVI

Napraviti javnu klasu **Trotinet** u paketu **trotinet** koja može da se serijalizuje i ima **(2p)**:
* Privatne atribute **oznaka** (npr. "TR-0042"), **tip** (TipTrotineta), **cenaPoSatu** (npr. 250) i **iznajmljenOd** (GregorianCalendar).
* Odgovarajuće javne get i set metode za ove atribute. Oznaka ne sme biti null, ne sme sadržati blanko znak i mora imati bar 5 znakova. Tip ne sme biti null. Cena po satu mora biti veća od nule. Datum od kada je trotinet iznajmljen može biti null, ali ako nije, mora da se odnosi na prošlost. U slučaju unosa nedozvoljenih vrednosti baciti izuzetak klase IllegalArgumentException. **(8p)**
* Redefinisanu **equals** metodu klase Object koja vraća true ako su atributi oznaka i tip jednaki istoimenim atributima unetog objekta, a u suprotnom false. **(2p)**
* Redefinisanu **toString** metodu klase Object koja vraća String sa svim podacima o trotinetu. **(1p)**

Napraviti javni interfejs **IznajmljivanjeTrotineta** u paketu **trotinet.renta** koji ima **(2p)**:
* Javnu metodu **iznajmi** koja kao parametar dobija oznaku trotineta i ne vraća ništa. Metoda može da baci TrotinetException. **(1p)**
* Javnu metodu **vrati** koja kao parametar dobija oznaku trotineta i vraća realan broj. Metoda može da baci TrotinetException. **(1p)**

Napraviti javnu klasu **RentaTrotineta** u paketu **trotinet.renta** koja implementira interfejs IznajmljivanjeTrotineta i ima **(2p)**:
* Privatni atribut **trotineti** koji predstavlja niz objekata klase Trotinet.
* Javni konstruktor koji kao parametar dobija kapacitet i inicijalizuje niz na taj kapacitet. Ako je uneti broj nula ili manji, niz inicijalizovati na kapacitet 20. **(2p)**
* Javnu metodu **unesi** koja kao parametar prima objekat klase Trotinet i unosi ga u niz na prvo slobodno mesto. Mesto je slobodno ako je element na tom mestu NULL. Ako je uneti objekat null, ako isti trotinet već postoji u nizu ili ako u nizu nema mesta, baciti TrotinetException. **(5p)**
* Javnu metodu **ucitajIzFajla** koja kao parametar dobija naziv tekstualnog fajla iz kojeg učitava trotinete i unosi ih u niz pozivom metode unesi. Podaci o svakom trotinetu su u posebnom redu, u formatu `<oznaka>#<tip>#<cena po satu>` (npr. TR-0042#GRADSKI#250). Ako podaci u nekom redu nisu ispravni, taj red preskočiti, ispisati poruku izuzetka na ekranu i nastaviti sa sledećim redom. U slučaju greške pri radu sa fajlom baciti TrotinetException. **(6p)**
* Implementiranu metodu **iznajmi** koja u nizu traži trotinet sa unetom oznakom. Ako takav trotinet ne postoji, ili postoji ali je već iznajmljen (iznajmljenOd NIJE null), metoda baca TrotinetException sa odgovarajućom porukom. U suprotnom postavlja datum iznajmljivanja **na jedan minut pre trenutnog datuma i vremena**. Obratiti pažnju na prazna mesta u nizu. **(6p)**
* Implementiranu metodu **vrati** koja u nizu traži trotinet sa unetom oznakom. Ako takav trotinet ne postoji ili nije iznajmljen, baca TrotinetException. Kada ga nađe, računa broj započetih sati od trenutka iznajmljivanja (npr. 1h i 10min se računa kao 2 sata), množi ga cenom po satu, postavlja iznajmljenOd na null i vraća ukupnu cenu. Osim toga, serijalizuje vraćeni trotinet u fajl "istorija.out", ali tako da se ranije serijalizovani trotineti u tom fajlu ne obrišu, već se ovaj doda. **(10p)**
* Javnu metodu **vratiSlobodne** koja vraća niz trotineta koji trenutno nisu iznajmljeni. Niz treba da bude tačno tolike dužine koliko ima takvih trotineta. **(5p)**

# Zadatak 1b – Ispravka koda

U produžetku teksta je dat kod metode koja bi trebalo da na ekranu ispiše "stepenice" od cifara: u prvom redu jednu jedinicu, u drugom dve dvojke, i tako do četiri četvorke:

	1
	22
	333
	4444

Dati kod se kompajlira, ali ne radi ono što treba. Napraviti javnu klasu **Stepenice** u paketu **ispravka_koda**, prekucati u nju kod koji je dat i, __uz minimalne izmene__, ispraviti ga tako da funkcioniše kako treba. Napraviti test klasu i, koristeći njenu main metodu, pozvati metodu **ispisiStepenice()** i proveriti njen rad.

	package ispravka_koda;

	public class Stepenice {

		public static void ispisiStepenice() {
			for (int i = 1; i < 4; i++) {
				for (int j = 1; j <= i; j++)
					System.out.print(j);
			}
			System.out.println();
		}
	}
