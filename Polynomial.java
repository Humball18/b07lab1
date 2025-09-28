import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import java.io.FileWriter;
import java.io.IOException;

class Polynomial{
	//fields
	private double[] coefficients;
	private int[] exponents;
	
	
	//constructors
	public Polynomial() {
		coefficients = new double[]{0};
		exponents = new int[]{0};
	}
	
	public Polynomial(double[] arr1, int[] arr2) {
		coefficients = new double[arr1.length];
		exponents = new int[arr2.length];
		for (int i=0; i<arr1.length; i++) {
			coefficients[i] = arr1[i];
			exponents[i] = arr2[i];
		}
		
		int n = arr1.length;
		
		for (int i = 0; i < n - 1; i++) {
		    for (int j = 0; j < n - 1 - i; j++) {
		        if (exponents[j] > exponents[j + 1]) {
		            int temp_ex = exponents[j];
		            double temp_co = coefficients[j];
		            exponents[j] = exponents[j + 1];
		            exponents[j + 1] = temp_ex;
		            coefficients[j] = coefficients[j + 1];
		            coefficients[j + 1] = temp_co;
		        }
		    }
		}
	}
	
	public Polynomial(File file) throws FileNotFoundException{
		Scanner sc = new Scanner(file); 
		
		String line = "";
	    if (sc.hasNextLine()) {
	        line = sc.nextLine();
	    }

	    String[] terms = line.split("(?=[+-])");

	    sc.close();
	    
	    coefficients = new double[terms.length];
	    exponents = new int[terms.length];
	    
	    for(int i=0; i<terms.length; i++) {
	    	String term = terms[i];
	    	
	    	if (!term.contains("x")) {
	            coefficients[i] = Double.parseDouble(term);
	            exponents[i] = 0;
	        }
	    	else {
	    		int xIndex = term.indexOf("x");
	    		String coPart = term.substring(0, xIndex);
	    		String expPart = term.substring(xIndex + 1);
	    		
	    		if (coPart.equals("") || coPart.equals("+")) {
	                coefficients[i] = 1;
	            }
	    		else if (coPart.equals("-")) {
	    			coefficients[i] = -1;
	    		}
	    		else {
	    			coefficients[i] = Double.parseDouble(coPart);
	    		}
	    		
	            if (expPart.equals("")) {
	                exponents[i] = 1; 
	            } else {
	                exponents[i] = Integer.parseInt(expPart);
	            }
	    	}
	    }
	    
	    int n = terms.length;
	    for (int i = 0; i < n - 1; i++) {
	        for (int j = 0; j < n - 1 - i; j++) {
	            if (exponents[j] > exponents[j + 1]) {
	                int temp_ex = exponents[j];
	                double temp_co = coefficients[j];
	                exponents[j] = exponents[j + 1];
	                exponents[j + 1] = temp_ex;
	                coefficients[j] = coefficients[j + 1];
	                coefficients[j + 1] = temp_co;
	            }
	        }
	    }
	}
	//methods
	
	public Polynomial add(Polynomial poly) {
//		int max_expo = Math.max(this.coefficients.length, poly.coefficients.length);
//		double[] new_coefficients = new double[max_length];
//		int[] new_exponents = new int[max_length];
		int total = this.exponents.length + poly.exponents.length;
		for (int i=0; i < this.exponents.length; i++) {
			for(int j=0; j < poly.exponents.length; j++) {
				if (this.exponents[i]==poly.exponents[j])
					total--;
			}
		}
		
		double[] new_coefficients = new double[total];
		int[] new_exponents = new int[total];
		
		int i=0, j=0, k=0;
		
		while(i < this.exponents.length && j < poly.exponents.length) {
			if(this.exponents[i]<poly.exponents[j]) {
				new_coefficients[k] = this.coefficients[i];
				new_exponents[k] = this.exponents[i];
				i++;
				k++;
			}
			else if(this.exponents[i]==poly.exponents[j]) {
				new_coefficients[k] = this.coefficients[i] + poly.coefficients[j];
				new_exponents[k] = this.exponents[i];
				i++;
				j++;
				k++;
			}
			else {
				new_coefficients[k] = poly.coefficients[j];
				new_exponents[k] = poly.exponents[j];
				j++;
				k++;
			}
		}
		
		while (i<this.exponents.length) {
			new_coefficients[k] = this.coefficients[i];
			new_exponents[k] = this.exponents[i];
			i++;
			k++;
		}
		
		while (j<poly.exponents.length) {
			new_coefficients[k] = poly.coefficients[j];
			new_exponents[k] = poly.exponents[j];
			j++;
			k++;
		}
		
		return new Polynomial(new_coefficients, new_exponents);
	}
	
	public double evaluate(double x) {
		double result = 0;
		for(int i=0; i<this.coefficients.length; i++) {
			result = result + this.coefficients[i] * Math.pow(x, exponents[i]);
		}
		return result;
	}
	
	public boolean hasRoot(double x) {
		return 0==this.evaluate(x);
	}
	
	private static void mergePoly(double[] co_arr, int[] exp_arr, int left, int mid, int right) {
	    int n1 = mid - left + 1;
	    int n2 = right - mid;

	    double[] co_leftArr = new double[n1];
	    int[] exp_leftArr = new int[n1];
	    double[] co_rightArr = new double[n2];
	    int[] exp_rightArr = new int[n2];

	    for (int i = 0; i < n1; i++) {
	        co_leftArr[i] = co_arr[left + i];
	        exp_leftArr[i] = exp_arr[left + i];
	    }
	    for (int j = 0; j < n2; j++) {
	        co_rightArr[j] = co_arr[mid + 1 + j];
	        exp_rightArr[j] = exp_arr[mid + 1 + j];
	    }

	    int i = 0, j = 0, k = left;

	    while (i < n1 && j < n2) {
	        if (exp_leftArr[i] <= exp_rightArr[j]) {
	            co_arr[k] = co_leftArr[i];
	            exp_arr[k] = exp_leftArr[i];
	            i++;
	        } 
	        else {
	            co_arr[k] = co_rightArr[j];
	            exp_arr[k] = exp_rightArr[j];
	            j++;
	        }
	        k++;
	    }

	    while (i < n1) {
	        co_arr[k] = co_leftArr[i];
	        exp_arr[k] = exp_leftArr[i];
	        i++;
	        k++;
	    }
	    
	    while (j < n2) {
	        co_arr[k] = co_rightArr[j];
	        exp_arr[k] = exp_rightArr[j];
	        j++;
	        k++;
	    }
	}
	
	private static void mergeSortPoly(double[] co_arr, int[] exp_arr, int left, int right) {
	    if (left >= right) {
	        return;
	    }

	    int mid = left + (right - left) / 2;
	    mergeSortPoly(co_arr, exp_arr, left, mid);
	    mergeSortPoly(co_arr, exp_arr, mid + 1, right);
	    mergePoly(co_arr, exp_arr, left, mid, right);
	}

	public Polynomial multiply(Polynomial Poly) {	
		int total = this.exponents.length * Poly.exponents.length;
		
		double[] temp_coefficients = new double[total];
		int[] temp_exponents = new int[total];
		
		for (int i = 0; i < this.exponents.length; i++) {
	        for (int j = 0; j < Poly.exponents.length; j++) {
	            int index = i * Poly.exponents.length + j;
	            temp_coefficients[index] = this.coefficients[i] * Poly.coefficients[j];
	            temp_exponents[index] = this.exponents[i] + Poly.exponents[j];
	        }
	    }
		
		mergeSortPoly(temp_coefficients, temp_exponents, 0, total - 1);
		
		double[] final_coefficients = new double[total];
		int[] final_exponents = new int[total];
		
		final_coefficients[0] = temp_coefficients[0];
		final_exponents[0] = temp_exponents[0];
		
		int current_len = 1;
		
		if(total>1) {
			for(int i=1; i<total; i++) {
				if(temp_exponents[i] == final_exponents[current_len - 1]) {
					final_coefficients[current_len - 1] = final_coefficients[current_len - 1] + temp_coefficients[i];
				}
				else {
					current_len++;
					final_coefficients[current_len - 1] = temp_coefficients[i];
					final_exponents[current_len - 1] = temp_exponents[i];
				}
			}
		}
		
		double[] output_coefficients = new double[current_len];
		int[] output_exponents = new int[current_len];
		
		for(int i=0; i<current_len; i++) {
			output_coefficients[i] = final_coefficients[i];
			output_exponents[i] = final_exponents[i];
		}
		
		return new Polynomial(output_coefficients, output_exponents);
	}
	
	public void saveToFile(String filename) throws IOException {
		FileWriter fw = new FileWriter(filename);
		
		for (int i = 0; i < coefficients.length; i++) {
		    String coStr = "";
		    if (coefficients[i] > 0 && i != 0) coStr += "+";

		    if (coefficients[i] == 1 && exponents[i] != 0) {
		    	coStr += "";
		    }
		    else if (coefficients[i] == -1 && exponents[i] != 0) {
		        coStr += "-";
		    }
		    else {
		        coStr += coefficients[i];
		    }

		    if (exponents[i] == 0) {
		    	coStr += "";
		    }
		    else if (exponents[i] == 1) {
		        coStr += "x";
		    } 
		    else {
		        coStr += "x" + exponents[i];
		    }

		    fw.write(coStr);
		}
		fw.close();
	}
	
}

