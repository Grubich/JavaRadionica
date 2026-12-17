# Zadatak 3 – Rezervacije u restoranu

Napraviti javnu klasu **RezervacijaException** u paketu **restoran.izuzeci** koja predstavlja **neproveravani** izuzetak i ima **(2p)**:
* Javni konstruktor koji kao parametar prima tekst izuzetka i poziva konstruktor nadklase prosleđujući mu taj tekst. **(1p)**

Napraviti javnu klasu **Rezervacija** u paketu **restoran.rezervacija** koja ima **(2p)**:
* Privatne atribute **imeGosta**, **brojOsoba** (ceo broj) i **termin** (datum i vreme rezervacije – LocalDateTime).
* Odgovarajuće javne get i set metode za ove atribute. Ime gosta ne sme biti null niti kraće od dva znaka. Broj osoba mora biti od 1 do 12. Termin ne sme biti null i mora biti u budućnosti. U slučaju unosa nedozvoljenih vrednosti baciti izuzetak klase RezervacijaException. **(ukupno 7p)**
* Redefinisanu **equals** metodu klase Object. Metoda prvo proverava da li je uneti objekat klase Rezervacija, pa ako nije, baca izuzetak klase RezervacijaException. Metoda vraća true ako su vrednosti atributa imeGosta i termin jednake vrednostima istoimenih atributa unetog objekta, a u suprotnom false. **(1p)**
* Redefinisanu metodu **toString** koja vraća String sa svim podacima o rezervaciji u formatu: "GOST: ####, OSOBA: ##, TERMIN: dd.MM. u HH:mm". **(2p)**

Napraviti javnu **vizuelnu klasu** **RestoranGUI** u paketu **restoran.gui**. Naslov prozora je "Restoran", centralni deo ekrana zauzima editor (koji se širi kada se prozor razvuče), a sa leve strane su polja za unos: Ime gosta, Broj osoba, Dan, Mesec, Sat i Minut. Na dnu su dugmad "Unesi", "Učitaj", "Ispiši" i "Izađi". Kada se pritisne dugme X u uglu prozora, isključuje se cela aplikacija. **(ukupno 11p)**
* Klasa RestoranGUI treba da sadrži privatni atribut **rezervacije** koji predstavlja listu objekata klase Rezervacija. Inicijalizovati ovu listu __u okviru konstruktora__ kao ArrayList. **(3p)**
* Kada se pritisne dugme "Unesi", preuzimaju se svi podaci iz polja za unos i pravi se novi objekat klase Rezervacija. Termin se unosi preko dana, meseca, sata i minuta, a godinu treba postaviti kao trenutnu godinu. Objekat se unosi **na prvo mesto** u listi samo ako ista rezervacija ne postoji u listi. Ako već postoji, prikazati poruku greške pomoću JOptionPane. Osim toga, potrebno je upisati celu listu u tekstualni fajl "rezervacije.txt", svaku rezervaciju u poseban red, u formatu `<ime gosta>#<broj osoba>#<termin>`, gde je termin ono što vraća metoda toString klase LocalDateTime (npr. 2026-12-31T20:05). U slučaju izuzetka prikazati njegovu poruku pomoću JOptionPane. **(10p)**
* Kada se pritisne dugme "Učitaj", iz fajla "rezervacije.txt" treba učitati rezervacije u novu listu i postaviti je kao novu vrednost atributa rezervacije. Termin se iz teksta pravi metodom LocalDateTime.parse. Redove sa neispravnim podacima (npr. termin koji je u međuvremenu prošao) preskočiti, a na kraju prikazati koliko je redova preskočeno. U slučaju izuzetka prikazati poruku pomoću JOptionPane. **(4p)**
* Kada se pritisne dugme "Ispiši", u editoru treba ispisati sve rezervacije iz liste (jedan red po rezervaciji), a ispod njih statistiku: ukupan broj rezervacija, ukupan broj gostiju i ime gosta sa najvećom rezervacijom. Pre ispisa obrisati sadržaj editora. **(7p)**
* Kada se pritisne dugme "Izađi", pomoću JOptionPane treba pitati korisnika da li želi da izađe iz aplikacije. Ako izabere da želi, aplikacija se isključuje, a ako izabere bilo šta drugo, ne dešava se ništa. **(3p)**

# Zadatak 3b – Ispravka koda

U produžetku teksta je dat kod metode koja bi trebalo da sa tastature učitava cele brojeve (kraj unosa je kad se unese nešto što nije ceo broj), da sve parne brojeve upiše u tekstualni fajl "parni.txt", svaki u poseban red, i da na kraju na ekranu ispiše njihov zbir.

Dati kod se kompajlira, ali ne radi ono što treba. Napraviti javnu klasu **ParniBrojevi** u paketu **ispravka_koda**, prekucati u nju kod koji je dat i, __uz minimalne izmene__, ispraviti ga tako da funkcioniše kako treba. Napraviti test klasu i, koristeći njenu main metodu, pozvati metodu **ucitajParne()** i proveriti njen rad.

	package ispravka_koda;

	import java.io.FileWriter;
	import java.io.IOException;
	import java.io.PrintWriter;
	import java.util.Scanner;

	public class ParniBrojevi {

		public static void ucitajParne() {
			Scanner s = new Scanner(System.in);
			int zbir = 0;
			try {
				PrintWriter out = new PrintWriter(new FileWriter("parni.txt"));
				while (s.hasNextInt()) {
					int broj = s.nextInt();
					if (broj % 2 == 1) {
						out.println(broj);
						zbir = broj;
					}
				}
				System.out.println("Zbir parnih: " + zbir);
			} catch (IOException e) {
				System.out.println(e.getMessage());
			}
			s.close();
		}
	}
