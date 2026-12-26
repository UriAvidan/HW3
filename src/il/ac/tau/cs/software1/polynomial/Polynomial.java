package il.ac.tau.cs.software1.polynomial;

import java.util.Arrays;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.
	private double[] coefficients;
	
	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		// TODO (Question 1): implement
		this.coefficients = new double[]{0.0};
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		// TODO (Question 1): implement
		this.coefficients = trimArray(coefficients);
	}


	private double[] trimArray(double[] array){
		int degree = 0;
		for (int i = array.length-1; i >=0; i--){
			if(array[i] != 0) {
				degree = i;
				break;
			}
		}

		return Arrays.copyOf(array, degree+1);
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		// TODO (Question 1): implement
		return this.coefficients.length - 1;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		// TODO (Question 1): implement
		if (this.getDegree() < n) return 0.0;
		else return this.coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 
	 */
	public void setCoefficient(int n, double c) {
		// TODO (Question 2): implement
		if (this.getDegree() >= n) {
			this.coefficients[n] = c;
		}
		else{
			this.coefficients = Arrays.copyOf(coefficients, n+1);
			this.coefficients[n] = c;
		}
		this.coefficients = trimArray(this.coefficients);
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		// TODO (Question 3): implement
		int degree = Math.max(polynomial.getDegree(), this.getDegree());
		double[] new_coefficients = new double[degree+1];
		for (int i = 0; i <= degree; i++) {
			new_coefficients[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		return new Polynomial(new_coefficients);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		// TODO (Question 3): implement
		double[] new_coefficients = new double[this.getDegree() + 1];
		for (int i = 0; i < this.getDegree() + 1; i++) {
			new_coefficients[i] = this.getCoefficient(i) * a;
		}
		return new Polynomial(new_coefficients);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		// TODO (Question 4): implement
		double sum = 0;
		for (int i = 0; i < this.getDegree() + 1; i++){
			sum += this.getCoefficient(i)*(Math.pow(x, i));
		}
		return sum;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		// TODO (Question 5): implement
		double[] new_coefficients = new double[this.getDegree()];
		for (int i = 0; i < this.getDegree(); i++) {
			new_coefficients[i] = this.getCoefficient(i+1) * (i+1);
		}
		return new Polynomial(new_coefficients);	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		// TODO (Question 6): implement
		return (this.getFirstDerivation().computePolynomial(x) == 0 &&
		 this.getFirstDerivation().getFirstDerivation().computePolynomial(x) != 0);
	}
}
