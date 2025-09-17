
class Polynomial{
	//fields
	private double[] coefficients;
	
	//methods
	public Polynomial() {
		coefficients = new double[]{0};
	}
	
	public Polynomial(double[] arr) {
		coefficients = new double[arr.length];
		for (int i=0; i<arr.length; i++) {
			coefficients[i] = arr[i];
		}
	}
	
	public Polynomial add(Polynomial poly) {
		int max_length = Math.max(this.coefficients.length, poly.coefficients.length);
		double[] new_poly = new double[max_length];
		if(this.coefficients.length < poly.coefficients.length) {
			for(int i=0; i<max_length; i++) {
				if(i>=this.coefficients.length)
					new_poly[i] = poly.coefficients[i];
				else {
					new_poly[i] = this.coefficients[i] + poly.coefficients[i];
				}
			}
		}
		
		else {
			for(int i=0; i<max_length; i++) {
				if(i>=poly.coefficients.length)
					new_poly[i] = this.coefficients[i];
				else {
					new_poly[i] = this.coefficients[i] + poly.coefficients[i];
				}
			}
		}
		return new Polynomial(new_poly);
	}
	
	public double evaluate(double x) {
		double result = 0;
		for(int i=0; i<this.coefficients.length; i++) {
			result = result + this.coefficients[i] * Math.pow(x, i);
		}
		return result;
	}
	
	public boolean hasRoot(double x) {
		return 0==this.evaluate(x);
	}
}

