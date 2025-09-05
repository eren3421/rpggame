import java.util.concurrent.CountDownLatch;

public class Duello {
	private Karakter s1;
	private Karakter s2;
	private CountDownLatch latch1;
	private CountDownLatch latch2;
	public Duello() {
		s1=null;
		s2=null;
		latch1=null;
		latch2=null;
	}
	public Duello(Karakter s1,Karakter s2) {
		this.s1=s1;
		this.s2=s2;
		this.s1.setColor("\u001B[34m");
		this.s2.setColor("\u001B[31m");
		s1.setOpponent(s2);
		s2.setOpponent(s1);
	}
	public void start() throws InterruptedException{
		this.latch1=new CountDownLatch(1);
		this.latch2=new CountDownLatch(2);
		s1.reset(latch1, latch2);
		s2.reset(latch1, latch2);
		new Thread(s1).start();
		new Thread(s2).start();
		System.out.println("\u001B[33m"+"Dövüş başladı");
		System.out.println("3...2...1..."+"\u001B[0m");
		Thread.sleep(3000);
		latch1.countDown();
		while(latch2.getCount()>0) {
			
		}
		latch2.await();
		if(s2.getCan().get()<=0) {
			if(s1.getCan().get()<=0) {
				System.out.println("\u001B[32m"+"Maç berabere"+"\u001B[0m");
			}
			else {
				System.out.println("\u001B[34m"+"Oyuncu kazandı Kalan can:"+s1.getCan()+"\u001B[0m");
			}
		}
		else {
			System.out.println("\u001B[31m"+"Rakip kazandı Kalan can: "+s2.getCan()+"\u001B[0m");
		}
		s1.reset(latch1, latch2);
		s2.reset(latch1, latch2);
	}
}
