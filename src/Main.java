import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
public class Main {
	public static void main(String[] args) throws UnsupportedAudioFileException, IOException, LineUnavailableException {
		
		Scanner in=new Scanner(System.in);
		String secenek;
		List<Karakter> liste=new ArrayList<Karakter>();
		List<Karakter> liste1=new ArrayList<Karakter>();
		Karakter d1=new Ejderha();
		d1.setIsim("ejderha1 ejderha");
		liste1.add(d1);
		Karakter d2=new Ork();
		d2.setIsim("ork1 ork");
		liste1.add(d2);
		d2=new YETI();
		d2.setIsim("yeti1 yeti");
		liste1.add(d2);
		Karakter k1=new Savasci();
		k1.setIsim("savaşçı1 savaşçı");
		liste.add(k1);
		Karakter k2=new Buyucu();
		k2.setIsim("büyücü1 büyücü");
		liste.add(k2);
		Karakter k3=new Kovboy();
		k3.setIsim("kovboy1 kovboy");
		liste.add(k3);
		Random r = new Random();
		File menu=new File("src/metin-2-soundtrack-enter-the-east.wav");
		File oyun=new File("src/zngfthm.wav");
		Muzik m1=new Muzik(menu);
		Muzik o1=null;
		do {
			System.out.println("=== RPG SAVAŞ OYUNLARI===\n1-Karakter oluştur\n2-Savaş\n3-Karakter Bilgileri\n4-Çıkış\nSeçimini yap:");
			secenek=in.nextLine();
			if(secenek.equals("1")){
				System.out.println("Karakter adı giriniz:");
				String ad=in.nextLine();
				System.out.println("Karakter türü giriniz:");
				String tur=in.nextLine();
				Karakter t=null;
				if(tur.trim().toLowerCase().equals("savaşçı")) {
					t=new Savasci();
					t.setIsim(ad+" "+tur);
					liste.add(t);
				}
				else if(tur.trim().toLowerCase().equals("kovboy")) {
					t=new Kovboy();
					t.setIsim(ad+" "+tur);
					liste.add(t);
				}
				else if(tur.trim().toLowerCase().equals("büyücü")) {
					t=new Buyucu();
					t.setIsim(ad+" "+tur);
					liste.add(t);
				}
				else if(tur.trim().toLowerCase().equals("ork")) {
					t=new Ork();
					t.setIsim(ad+" "+tur);
					liste1.add(t);
				}
				else if(tur.trim().toLowerCase().equals("ejderha")) {
					t=new Ejderha();
					t.setIsim(ad+" "+tur);
					liste1.add(t);
				}
				else {
					System.out.println("Karakter oluşturulamadı !!");
					continue;
				}
				System.out.println("Karakter oluşturuldu");
			}
			else if(secenek.equals("2")){
				System.out.println("Seçmek istediğin karakter numarasını gir:");
				int x=0;
				do {
					System.out.println("Karakter seçiniz");
					x=in.nextInt();
				}while(x>liste.size()||x<1);
				in.nextLine();
				Karakter oyuncu=liste.get(x-1);
				Karakter rakip=liste1.get(r.nextInt(liste1.size()));
				m1.beklet();
				o1=new Muzik(oyun);
				System.out.println("\u001B[31m"+"Rakibin "+rakip.getIsim()+"\u001B[0m");
				Duello duel=new Duello(oyuncu,rakip);
				try {
					duel.start();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				o1.kapat();
				m1.ac();
			}
			else if(secenek.equals("3")){
				goster(liste,liste1);
			}
			else if(secenek.equals("4")){
				System.out.println("Oyundan çıkılıyor...");
				m1.kapat();
				break;
			}
			else {
				System.out.println("Geçerli giriş yapınız !!!");
			}
		}while(!secenek.equals("4"));
		in.close();
	}
	public static void goster(List<Karakter> x1,List<Karakter> x2) {
		System.out.println("\u001B[34m"+"--ANA KARAKTERLER--"+"\u001B[0m");
		for(int i=0;i<x1.size();i++) {
			System.out.println("\u001B[34m"+(i+1)+"-"+x1.get(i)+"\u001B[0m");
		}
		System.out.println("\u001B[31m"+"--DÜŞMAN KARAKTERLER--"+"\u001B[0m");
		for(int i=0;i<x2.size();i++) {
			System.out.println("\u001B[31m"+(i+1)+"-"+x2.get(i)+"\u001B[0m");
		}
	}
}
