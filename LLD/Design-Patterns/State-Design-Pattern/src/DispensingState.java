public class DispensingState implements State{

    VendingMachine machine;

    public DispensingState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void insertMoney() {
        System.out.println("Please wait!!");
    }

    @Override
    public void selectProduct() {
        System.out.println("Already Dispensing");
    }

    @Override
    public void dispense() {
        System.out.println("Dispensing Product ##");
        machine.setState(machine.getNoMoneyState());
    }

}
