public class NoMoneyState implements State {

    VendingMachine machine;

    public NoMoneyState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void insertMoney() {
        System.out.println("Money Inserted");
        machine.setState(machine.getHasMoneyState());
    }

    @Override
    public void selectProduct() {
        System.out.println("Insert Money First!!");
    }

    @Override
    public void dispense() {
        System.out.println("Insert Money First!!");
    }

}
