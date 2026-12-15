public class Kalkulator {
    public static String zamienZDziesietnegoNaInnySystem(int liczba, int system){
        String wynik = "";
        while(liczba>0){
            int cyfra = liczba % system;
            if(cyfra>9){
                wynik = (char)(cyfra+55) + wynik;

            }
            else{
                wynik = cyfra + wynik;
            }
            liczba = liczba / system;
        }
        return wynik;
    }
    public static int zamienNaSystemDziesietnyZInnegoSystemu(String liczbaTekstow, int system){
        int wynik = 0;
        int potega = 1;
        for(int i = liczbaTekstow.length()-1;  i>=0; i--){
            if((int)liczbaTekstow.charAt(i)>=(int)'A' && (int)liczbaTekstow.charAt(i)<=(int)'F'){
                wynik = wynik + potega*Integer.parseInt(liczbaTekstow.charAt(i)+"");
            }

            potega = potega *system;
        }
        return wynik;
    }

}
