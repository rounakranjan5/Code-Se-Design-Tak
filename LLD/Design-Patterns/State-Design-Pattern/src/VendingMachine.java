// context class

public class VendingMachine {

    private State noMoneyState;
    private State hasMoneyState;
    private State dispensingState;

    private State currentState;

    public VendingMachine(){
        noMoneyState=new NoMoneyState(this);
        hasMoneyState=new HasMoneyState(this);
        dispensingState=new DispensingState(this);

        currentState=noMoneyState;
    }

    public void setState(State state){
        currentState=state;
    }

    public State getNoMoneyState() {
        return noMoneyState;
    }

    public State getHasMoneyState() {
        return hasMoneyState;
    }

    public State getDispensingState() {
        return dispensingState;
    }

    public void insertMoney(){
        currentState.insertMoney();
    }

    public void selectProduct(){
        currentState.selectProduct();
    }

    public void dispense(){
        currentState.dispense();
    }

}
