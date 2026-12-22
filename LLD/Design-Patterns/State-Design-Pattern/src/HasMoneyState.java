public class HasMoneyState implements State{

    VendingMachine machine;

    public HasMoneyState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void insertMoney() {
        System.out.println("Money Already Inserted");
    }

    @Override
    public void selectProduct() {
        System.out.println("Product Selected ##");
        machine.setState(machine.getDispensingState());
    }

    @Override
    public void dispense() {
        System.out.println("Select a Product first!!");
    }

}
