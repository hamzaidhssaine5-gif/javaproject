package javaprojects;

import java.util.Scanner;
import java.util.Stack;

public class tp2 {

    static Scanner sc = new Scanner(System.in);

    // EX1
    public static void ex1_sousSuiteCroissante() {
        System.out.println("Entrez les éléments du tableau (séparés par des espaces) :");
        String[] parts = sc.nextLine().split(" ");
        int[] t = new int[parts.length];
        for (int i = 0; i < parts.length; i++) t[i] = Integer.parseInt(parts[i]);

        int n = t.length;
        int[] dp = new int[n];
        int max = 1;

        for (int i = 0; i < n; i++) dp[i] = 1;

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (t[i] > t[j] && dp[i] < dp[j] + 1) dp[i] = dp[j] + 1;
            }
            if (dp[i] > max) max = dp[i];
        }
        System.out.println("Longueur de la plus longue sous-suite croissante : " + max);
    }

    // EX2
    public static void ex2_tableauPivot() {
        System.out.println("Entrez les éléments du tableau (séparés par des espaces) :");
        String[] parts = sc.nextLine().split(" ");
        int n = parts.length;
        int[] t = new int[n];
        for (int i = 0; i < n; i++) t[i] = Integer.parseInt(parts[i]);

        int[] maxGauche = new int[n];
        int[] minDroite = new int[n];

        maxGauche[0] = t[0];
        for (int i = 1; i < n; i++) maxGauche[i] = Math.max(maxGauche[i-1], t[i]);
        minDroite[n-1] = t[n-1];
        for (int i = n-2; i >= 0; i--) minDroite[i] = Math.min(minDroite[i+1], t[i]);

        System.out.print("Pivots : ");
        boolean aucun = true;
        for (int i = 0; i < n; i++) {
            boolean gaucheOK = (i==0) || (maxGauche[i-1] <= t[i]);
            boolean droiteOK = (i==n-1) || (minDroite[i+1] >= t[i]);
            if (gaucheOK && droiteOK) {
                System.out.print(t[i] + " ");
                aucun = false;
            }
        }
        if (aucun) System.out.print("Aucun");
        System.out.println();
    }

    // EX3
    public static void ex3_matriceSpirale() {
        System.out.print("Taille de la matrice (n) : ");
        int n = sc.nextInt();
        int[][] mat = new int[n][n];
        int haut = 0, bas = n-1, gauche = 0, droite = n-1, val=1;

        while (val <= n*n) {
            for (int j=gauche;j<=droite;j++) mat[haut][j]=val++;
            haut++;
            for (int i=haut;i<=bas;i++) mat[i][droite]=val++;
            droite--;
            for (int j=droite;j>=gauche;j--) mat[bas][j]=val++;
            bas--;
            for (int i=bas;i>=haut;i--) mat[i][gauche]=val++;
            gauche++;
        }

        System.out.println("Matrice spirale :");
        for (int[] ligne : mat) {
            for (int x : ligne) System.out.print(x + "\t");
            System.out.println();
        }
        sc.nextLine(); 
    }

    // EX4
    public static void ex4_rectangle1() {
        System.out.print("Nombre de lignes : ");
        int n = sc.nextInt();
        System.out.print("Nombre de colonnes : ");
        int m = sc.nextInt();
        int[][] mat = new int[n][m];
        System.out.println("Entrez la matrice (0 et 1) :");
        for (int i=0;i<n;i++) for (int j=0;j<m;j++) mat[i][j]=sc.nextInt();

        int maxSurface=0;
        int[] hauteur=new int[m];

        for (int i=0;i<n;i++) {
            for (int j=0;j<m;j++) hauteur[j] = (mat[i][j]==0 ? 0 : hauteur[j]+1);
            maxSurface = Math.max(maxSurface, surfaceHistogramme(hauteur));
        }
        System.out.println("Surface du plus grand rectangle de 1 : " + maxSurface);
        sc.nextLine();
    }

    private static int surfaceHistogramme(int[] h) {
        Stack<Integer> stack=new Stack<>();
        int max=0,i=0;
        while (i<h.length) {
            if (stack.isEmpty() || h[i]>=h[stack.peek()]) stack.push(i++);
            else {
                int top=stack.pop();
                int largeur=stack.isEmpty()? i : i - stack.peek() -1;
                max=Math.max(max, h[top]*largeur);
            }
        }
        while (!stack.isEmpty()) {
            int top=stack.pop();
            int largeur=stack.isEmpty()? i : i - stack.peek() -1;
            max=Math.max(max, h[top]*largeur);
        }
        return max;
    }

    // EX5
    public static void ex5_permutationCirculaire() {
        System.out.print("Taille du tableau : ");
        int n = sc.nextInt();
        int[] t = new int[n];
        System.out.println("Entrez les éléments :");
        for (int i=0;i<n;i++) t[i]=sc.nextInt();

        boolean valide = true;
        boolean[] present = new boolean[n+1];
        for (int x : t) {
            if (x<1 || x>n) { valide=false; break; }
            present[x]=true;
        }
        for (int i=1;i<=n;i++) if (!present[i]) valide=false;

        int idx=-1;
        for (int i=0;i<n;i++) if (t[i]==1) { idx=i; break; }
        for (int i=0;i<n;i++) if (t[(idx+i)%n] != i+1) valide=false;

        if (valide) System.out.println("Le tableau est une permutation circulaire valide.");
        else System.out.println("Le tableau n'est pas une permutation circulaire valide.");
        sc.nextLine();
    }

    // EX6
    public static void ex6_sommeMax() {
        System.out.println("Entrez les éléments du tableau :");
        String[] parts = sc.nextLine().split(" ");
        int[] t = new int[parts.length];
        for (int i=0;i<parts.length;i++) t[i]=Integer.parseInt(parts[i]);

        int maxCourant=t[0], maxGlobal=t[0];
        for (int i=1;i<t.length;i++) {
            maxCourant = Math.max(t[i], maxCourant + t[i]);
            maxGlobal = Math.max(maxGlobal, maxCourant);
        }
        System.out.println("Somme maximale d'une sous-suite contiguë : " + maxGlobal);
    }

    // EX7
    public static void ex7_majoritaire() {
        System.out.println("Entrez les éléments du tableau :");
        String[] parts = sc.nextLine().split(" ");
        int[] t = new int[parts.length];
        for (int i=0;i<parts.length;i++) t[i]=Integer.parseInt(parts[i]);

        int candidat=t[0], compteur=1;
        for (int i=1;i<t.length;i++) {
            if (t[i]==candidat) compteur++;
            else compteur--;
            if (compteur==0) { candidat=t[i]; compteur=1; }
        }

        compteur=0;
        for (int x:t) if (x==candidat) compteur++;
        if (compteur>t.length/2) System.out.println("Élément majoritaire : "+candidat);
        else System.out.println("Aucun élément majoritaire.");
    }

    // EX8
    public static void ex8_nombresAbsents() {
        System.out.println("Entrez les éléments du tableau :");
        String[] parts = sc.nextLine().split(" ");
        int[] t = new int[parts.length];
        for (int i=0;i<parts.length;i++) t[i]=Integer.parseInt(parts[i]);

        int n = t.length;
        boolean[] present=new boolean[n+1];
        for (int x:t) if (x>=1 && x<=n) present[x]=true;

        System.out.print("Éléments manquants : ");
        boolean aucun=true;
        for (int i=1;i<=n;i++) if (!present[i]) { System.out.print(i+" "); aucun=false; }
        if (aucun) System.out.print("Aucun");
        System.out.println();
    }

    // EX9
    public static void ex9_sommeDiagonales() {
        System.out.print("Taille de la matrice carrée : ");
        int n=sc.nextInt();
        int[][] mat=new int[n][n];
        System.out.println("Entrez la matrice :");
        for (int i=0;i<n;i++) for (int j=0;j<n;j++) mat[i][j]=sc.nextInt();

        int diag1=0, diag2=0;
        for (int i=0;i<n;i++) {
            diag1+=mat[i][i];
            diag2+=mat[i][n-1-i];
        }
        System.out.println("Somme diagonale principale : "+diag1);
        System.out.println("Somme diagonale secondaire : "+diag2);
        System.out.println("Différence absolue : "+Math.abs(diag1-diag2));
        sc.nextLine();
    }

    // EX10
    public static void ex10_matriceMagique() {
        int[][] mat=new int[3][3];
        System.out.println("Entrez les éléments de la matrice 3x3 :");
        for (int i=0;i<3;i++) for (int j=0;j<3;j++) mat[i][j]=sc.nextInt();

        int somme=mat[0][0]+mat[0][1]+mat[0][2];
        boolean magique=true;

       
        for (int i=0;i<3;i++) {
            int ligne=0, col=0;
            for (int j=0;j<3;j++) { ligne+=mat[i][j]; col+=mat[j][i]; }
            if (ligne!=somme || col!=somme) { magique=false; break; }
        }
       
        int diag1=mat[0][0]+mat[1][1]+mat[2][2];
        int diag2=mat[0][2]+mat[1][1]+mat[2][0];
        if (diag1!=somme || diag2!=somme) magique=false;

        if (magique) System.out.println("La matrice est magique !");
        else System.out.println("La matrice n'est pas magique.");
        sc.nextLine();
    }

   
    public static void main(String[] args) {
        int choix;
        do {
            System.out.println("\n=== MENU TP2 ===");
            System.out.println("1. Sous-suite maximale croissante");
            System.out.println("2. Tableau pivot");
            System.out.println("3. Matrice spirale");
            System.out.println("4. Plus grand rectangle de 1");
            System.out.println("5. Permutation circulaire");
            System.out.println("6. Sous-tableau somme maximale (Kadane)");
            System.out.println("7. Élément majoritaire");
            System.out.println("8. Nombres absents");
            System.out.println("9. Somme diagonale d'une matrice");
            System.out.println("10. Matrice magique 3x3");
            System.out.println("0. Quitter");
            System.out.print("Choisissez une option : ");
            choix = sc.nextInt();
            sc.nextLine(); // consommer le \n

            switch(choix) {
                case 1: ex1_sousSuiteCroissante(); break;
                case 2: ex2_tableauPivot(); break;
                case 3: ex3_matriceSpirale(); break;
                case 4: ex4_rectangle1(); break;
                case 5: ex5_permutationCirculaire(); break;
                case 6: ex6_sommeMax(); break;
                case 7: ex7_majoritaire(); break;
                case 8: ex8_nombresAbsents(); break;
                case 9: ex9_sommeDiagonales(); break;
                case 10: ex10_matriceMagique(); break;
                case 0: System.out.println("Fin du programme."); break;
                default: System.out.println("Option invalide !");
            }
        } while(choix != 0);
        sc.close();
    }
}


