import java.util.concurrent.CountDownLatch;

public class Savasci extends Karakter {
	public Savasci() {
		super();
	}
	public Savasci(String isim, int can, int guc, double savusturmaOrani){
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
		setCan(4000);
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
				Thread.sleep(1000);
				if(getCan().get()>0) {
					getOpponent().hasarAl(saldir());
				}
			}
			//getFinish().countDown();
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}finally {
			getFinish().countDown();
		}
	}
}
