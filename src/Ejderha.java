import java.util.concurrent.CountDownLatch;

public class Ejderha extends Karakter {
	public Ejderha() {
		super();
		setCan(1500);
		setSavusturmaOrani(0.2);
		setGuc(55);
	}
	public Ejderha(String isim, int can, int guc, double savusturmaOrani){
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
		setCan(1500);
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
				Thread.sleep(5000);
				if(getCan().get()>0) {
					getOpponent().hasarAl(saldir());
				}
			}
			getFinish().countDown();
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}/*finally {
			getFinish().countDown();
		}*/
	}
}
