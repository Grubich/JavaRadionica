# Zadatak 2 – Članarine u teretani

Napraviti javnu **apstraktnu** klasu **Clanarina** u paketu **teretana.clanarina** koja ima **(2p)**:
* Zaštićene atribute **clan** (String, ime i prezime člana), **pocetak** (LocalDate) i **brojMeseci** (ceo broj).
* Javne get metode za sve atribute, kao i set metode ali samo za atribute pocetak i brojMeseci. Početak ne sme biti null, a broj meseci mora biti u rasponu od 1 do 12. U slučaju unosa nedozvoljenih vrednosti baciti izuzetak klase RuntimeException. **(4p)**
* Javnu **apstraktnu** set metodu za atribut clan. **(1p)**
* Javne **apstraktne** metode **getTip** koja vraća String i **izracunajCenu** koja vraća realan broj. Nijedna nema parametre. **(2p)**
* Javnu metodu **getKraj** koja vraća datum isteka članarine (početak uvećan za broj meseci). **(2p)**
* Redefinisanu **toString** metodu klase Object koja vraća String sa svim podacima o članarini, uključujući tip, cenu i datum isteka (vrednosti koje vraćaju metode getTip, izracunajCenu i getKraj). **(2p)**

Napraviti javnu klasu **StudentskaClanarina** u paketu **teretana.clanarina** koja nasleđuje klasu Clanarina i ima **(2p)**:
* Implementiranu set metodu za atribut clan. Član ne sme biti null, mora imati bar 5 znakova i mora sadržati blanko znak. U slučaju unosa nedozvoljenih vrednosti baciti RuntimeException. **(3p)**
* Implementiranu metodu getTip koja vraća "studentska", i metodu izracunajCenu koja vraća 2500 dinara pomnoženo brojem meseci. **(2p)**

Napraviti javnu klasu **StandardnaClanarina** u paketu **teretana.clanarina** koja nasleđuje klasu Clanarina i ima **(2p)**:
* Implementiranu set metodu za atribut clan. Član ne sme biti null i mora imati bar 3 znaka. U slučaju unosa nedozvoljenih vrednosti baciti RuntimeException. **(2p)**
* Implementiranu metodu getTip koja vraća "standardna", i metodu izracunajCenu koja vraća 3500 dinara pomnoženo brojem meseci, uz popust od 10% ako je članarina na 6 ili više meseci. **(3p)**

Napraviti javnu **vizuelnu klasu** **ClanarinaGUI** u paketu **teretana.gui**. Naslov prozora je "Teretana", centralni deo ekrana zauzima editor (koji se širi kada se prozor razvuče), a sa leve strane su polja za unos: Član, Tip (padajuća lista sa stavkama "studentska" i "standardna"), Dan, Mesec i Godina početka i Broj meseci. Na dnu su dugmad "Unesi" i "Arhiviraj". Kada se pritisne dugme X u uglu prozora, isključuje se cela aplikacija. **(ukupno 11p)**
* Klasa ClanarinaGUI treba da sadrži privatni atribut **clanarine** koji predstavlja listu objekata klase Clanarina. Odmah inicijalizovati listu kao LinkedList. **(3p)**
* Kada se pritisne dugme "Unesi", preuzimaju se svi podaci iz polja za unos i pravi se novi objekat klase StudentskaClanarina ili StandardnaClanarina, u zavisnosti od izabrane stavke u padajućoj listi. Objekat se puni unetim podacima, dodaje u listu i ispisuje u novom redu editora (prethodni sadržaj editora se ne briše). U slučaju bilo kog izuzetka prikazati poruku izuzetka u posebnom prozoru korišćenjem klase JOptionPane. **(8p)**
* Kada se pritisne dugme "Arhiviraj", iz liste treba izbaciti sve članarine koje su istekle (datum isteka je pre današnjeg). Podatke o svim isteklim članarinama treba ispisati u editoru (prethodno obrisati njegov sadržaj) i upisati u tekstualni fajl "arhiva.txt", ali tako da se **prvo** ispišu/upišu sve studentske, **a onda** sve standardne članarine. U slučaju izuzetka prikazati poruku pomoću JOptionPane. **(11p)**

# Zadatak 2b – Ispravka koda

U produžetku teksta je dat kod metode koja kao parametar dobija niz Stringova u formatu "IME PREZIME" i za svaki od njih u posebnom redu ispisuje inicijale. Na primer, ako metoda dobije niz {"Pera Peric", "Ana Jovanovic"}, ispis na ekranu treba da bude:

	P.P.
	A.J.

Dati kod se kompajlira, ali ne radi ono što treba. Napraviti javnu klasu **Inicijali** u paketu **ispravka_koda**, prekucati u nju kod koji je dat i, __uz minimalne izmene__, ispraviti ga tako da funkcioniše kako treba. Napraviti test klasu i, koristeći njenu main metodu, pozvati metodu **ispisiInicijale()** i proveriti njen rad.

	package ispravka_koda;

	public class Inicijali {

		public static void ispisiInicijale(String[] imena) {
			for (int i = 0; i <= imena.length; i++) {
				String s = imena[i];
				int razmak = s.indexOf(' ');
				System.out.println(s.charAt(1) + "." + s.charAt(razmak) + ".");
			}
		}
	}
