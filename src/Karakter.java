import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class Karakter implements Runnable {
	private String isim;
	private AtomicInteger  can;
	private  int guc;
	private double savusturmaOrani;
	private Karakter opponent;
	private CountDownLatch start;
	private CountDownLatch finish;
	private String color;
	private final AtomicBoolean status=new AtomicBoolean(true);
	public Karakter(){
		this.isim = "";
		this.can = new AtomicInteger(100);
		this.guc = 25;
		this.savusturmaOrani = 0.6;
		color=null;
		opponent=null;
		status.set(true);
	}
	public void setOpponent(Karakter opponent) {
		this.opponent=opponent;
	}
	public CountDownLatch getStart() {
		return start;
	}
	public void setStart(CountDownLatch start) {
		this.start = start;
	}
	public CountDownLatch getFinish() {
		return finish;
	}
	public void setFinish(CountDownLatch finish) {
		this.finish = finish;
	}
	public Karakter getOpponent() {
		return opponent;
	}
	public Karakter(String isim, int can, int guc, double savusturmaOrani) {
		this.isim = isim;
		this.can = new AtomicInteger(can);
		this.guc = guc;
		this.savusturmaOrani = savusturmaOrani;
		this.color=null;
		this.opponent=null;
		this.status.set(true);
	}
	public boolean isStatus() {
		return status.get();
	}
	public void setStatus(boolean status) {
		this.status.set(status);
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public String getIsim() {
		return isim.substring(0,isim.lastIndexOf(" "));
	}
	public void setIsim(String isim) {
		this.isim = isim;
	}
	public AtomicInteger getCan() {
		return can;
	}
	public void setCan(int can) {
		this.can.set(can);
	}
	public int getGuc() {
		return guc;
	}
	public void setGuc(int guc) {
		this.guc = guc;
	}
	public double getSavusturmaOrani() {
		return savusturmaOrani;
	}
	public void setSavusturmaOrani(double savusturmaOrani) {
		this.savusturmaOrani = savusturmaOrani;
	}
	public void reset(CountDownLatch x, CountDownLatch y) {
		setCan(100);
		setStart(x);
		setFinish(y);;
		setStatus(true);
	} 
	public abstract void hasarAl(int miktar);
	public abstract int  saldir();
	public String toString() {
		String tur=isim.substring(isim.lastIndexOf(" ")+1,isim.length());
		return "Karakter adı "+isim.substring(0,isim.lastIndexOf(" "))+" Karakter türü "+tur.toUpperCase()+" Karakter canı "+can+" Karakter gücü "+guc+" Savunma "+savusturmaOrani;
	}
	
}
