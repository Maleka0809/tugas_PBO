/**
 * Study case Ticket Machine
 */
public class TicketMachine
{
    private int harga;       
    private int nominal_in;  
    private int total;       

    public TicketMachine(int x)
    {
        harga = x;
        nominal_in = 0;
        total = 0;
    }

    public int dpt_harga() {
        return harga;
    }
    
    public int dpt_nominal_in() {
        return nominal_in;
    }
    
    public void uang_msk(int a) {
        if (a > 0) {
            nominal_in = nominal_in + a;
        }
        else {
            System.out.println("masukin angka plus" + a);
        }
    }
    
    public void print_tiket() {
        if (nominal_in >= harga) {
            System.out.println("##################");
            System.out.println("# The BlueJ Line");
            System.out.println("# Ticket");
            System.out.println("# " + harga + " rupiah.");
            System.out.println("##################");
            System.out.println();
            
            total = total + harga;     

            int kembalian = nominal_in - harga;
            if (kembalian > 0) {
                System.out.println("Kembalian anda: " + kembalian + " rupiah.");
            }
            
            nominal_in = 0; 
        }
        else {
            System.out.println("Uang belum cukup. Masukkan: " + (harga - nominal_in));
        }
    }
}

