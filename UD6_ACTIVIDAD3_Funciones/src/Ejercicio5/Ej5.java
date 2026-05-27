package Ejercicio5;

import java.util.Scanner;

public class Ej5 {

	public static int sumaDivisores(int n) {
		int suma = 0;
		for (int i = 1; i < n; i++) {
			if (n % i == 0) {
				suma += i;
			}
		}
		return suma;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Número 1: ");
		int a = sc.nextInt();

		System.out.print("Número 2: ");
		int b = sc.nextInt();

		if (sumaDivisores(a) == b && sumaDivisores(b) == a) {
			System.out.println("Son amigos.");
		} else {
			System.out.println("No son amigos.");
		}
	}
}
