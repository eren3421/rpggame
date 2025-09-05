import java.util.concurrent.CountDownLatch;

public class Buyucu extends Karakter {
	public Buyucu() {
		super();
		setCan(300);
		setSavusturmaOrani(0.7);
		setGuc(30);
	}
	public Buyucu(String isim, int can, int guc, double savusturmaOrani){
		super(isim, can, guc,savusturmaOrani);
	}
	public void hasarAl(int miktar) {
		if(!isStatus())
			return;
		if(Math.random()<getSavusturmaOrani()) {
			System.out.println(getColor()+getIsim()+" saldırıyı savuşturdu"+"\u001B[0m");
		}
		else {
			//setCan(getCan()-miktar);
			getCan().updateAndGet(c -> Math.max(0, c - miktar));
			if(getCan().get()<=0) {
				//setCan(0);
				getOpponent().setStatus(false);
			}
			System.out.println(getColor()+getIsim()+" hasar aldı -"+miktar+" Kalan can: "+getCan()+"\u001B[0m");
		}
	}
	public int saldir() {
		return getGuc();
	}
	public void reset(CountDownLatch x, CountDownLatch y) {
		setCan(300);
		setStart(x);
		setFinish(y);;
		setStatus(true);
		//setOpponent(null);
	}
	public void run() {
		try {
			getStart().await();
			while(getCan().get()>0&&isStatus()) {
				//hasarAl(getOpponent().saldir());
				Thread.sleep(2000);
				if(getCan().get()>0) {
					getOpponent().hasarAl(saldir());
				}
				if(getCan().get()>0&&getCan().get()<300&&Math.random()<0.25&&isStatus()) {
					getCan().addAndGet(50);
					if(getCan().get()>600)
						setCan(600);
					System.out.println(getColor()+getIsim()+" +50 can bastı Kalan can:"+getCan()+"\u001B[0m");
				}
				
			}
			//getFinish().countDown();
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		getFinish().countDown();
	}
}

