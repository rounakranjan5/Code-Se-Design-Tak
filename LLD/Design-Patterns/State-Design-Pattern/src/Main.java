public class Main {

    public static void main(String[] args) {

        VendingMachine machine=new VendingMachine();

        machine.insertMoney();
        machine.selectProduct();
        machine.dispense();

        // ---------------
        machine.insertMoney();
        machine.dispense();

    }

}
