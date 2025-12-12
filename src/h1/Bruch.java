package h1;

public class Bruch {
	
	public int zaehler;
	public int nenner;
	
	public Bruch (int zaehler, int nenner) {
		 if (nenner == 0) {
	          throw new IllegalArgumentException("Ungültiger Bruch!");
	     }
		 
		 if (nenner < 0) {
	            zaehler = -zaehler;
	            nenner = -nenner;
	     }
		 
		this.zaehler = zaehler;
		this.nenner = nenner;
		
	}
	
	private int ggT (int x, int y) {
		x = Math.abs(x);
		y = Math.abs(y);
		
		if (x == 0) {
			return y; 
		}
		
        if (y == 0) {
        	return x;
        }
        
		while (y != 0) {
			int r = x % y;
			x = y;
			y = r; 
		}
		return x;
	}
	
	public void shorten () {
		int kürzen = ggT(this.zaehler, this.nenner);
		if (kürzen == 0) {
			return;
		}
		
		this.zaehler = this.zaehler / kürzen;
		this.nenner = this.nenner / kürzen;
		
		if (this.nenner < 0) {
            this.zaehler = -this.zaehler;
            this.nenner = -this.nenner;
        }
	}
	
	public boolean hasSameValueAs (Bruch b) {
		return this.zaehler * b.nenner == b.zaehler * this.nenner;
	}
}
