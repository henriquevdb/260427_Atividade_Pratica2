package trabalha_vet;

import java.util.Scanner;
import java.util.Arrays;

public class trabalho {

	public static void main(String[] args) {
		int i, j;
		int maior, menor, media;
		int N, escalar=0;
		Scanner teclado = new Scanner(System.in);
		
		System.out.print("Tamanho dos vetores: ");
		N = teclado.nextInt();
		
		int A[] = new int [N];
		int B[] = new int [N];
		int C[] = new int [N];
		int D[] = new int [2 * N];
		
		//Tamanho dos vetores
		
		media=A[0];
		for(i=0;i<A.length;i++) {
			System.out.print("Digite seu número A["+ i +"]: ");
			A[i]=teclado.nextInt();
			media=A[i]+media;
		}
		
		//Vetor A
		
		maior=A[0];
		
		for(i=0;i<A.length;i++) {
			if(A[i]>maior) {
				maior=A[i];
			}
		}
		media=media/i;
		System.out.print("O maior número de A é: "+ maior +"\n");
		System.out.print("A média é: "+ media +"\n\n");
		
		for(i=0;i<A.length;i++) {
			if(A[i]<media) {
				System.out.print("O número "+ A[i] + " do vetor A["+ i + "]"+" é menor que a média "+ media +"\n");
			}
			if(A[i]>media) {
				System.out.print("O número "+ A[i] + " do vetor A["+ i + "]"+" é maior que a média "+ media +"\n");
			}
		}
		System.out.print("\n");
		
		//Vetor B
		
		for(i=0;i<B.length;i++) {
			System.out.print("Digite seu número B["+ i +"]: ");
			B[i]=teclado.nextInt();
		}
		
		menor=B[0];
		for(i=0;i<B.length;i++) {
			if(B[i]<menor) {
				menor=B[i];
			}
		}
		System.out.print("menor número de B é: "+ menor +"\n");
		
		//Produto Escalar
		
		for(i=0;i<A.length;i++) {
				escalar = escalar + (A[i] * B[i]);
		}
		System.out.println("Produto escalar: " + escalar + "\n");
		
		//Vetor C
		
		for(i=0;i<C.length;i++) {
			C[i] = A[i] + B[i];
			System.out.print("vetor C["+ i + "] tem o número "+ C[i] + "\n");
		}
		System.out.print("\n");
		
		//Vetor C
		
		i=0;
		for(j=0;j<D.length;j++) {
			D[j] = A[i];
			System.out.print("vetor D["+ j + "] tem o número "+ D[j] + "\n");
			j++;
			D[j] = B[i];
			System.out.print("vetor D["+ j + "] tem o número "+ D[j] + "\n");
			i++;
		}
		Arrays.sort(D);
		System.out.println(Arrays.toString(D)); 
		
		for (i=0;i<D.length/2;i++) {
            int temp = D[i];
            D[i] = D[D.length - 1 - i];
            D[D.length - 1 - i] = temp;
        }
        System.out.println(Arrays.toString(D));
		
	}
}
