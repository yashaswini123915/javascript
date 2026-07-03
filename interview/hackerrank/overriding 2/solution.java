class BiCycle {
    String define_me() {
        return "a vehicle with pedals.";
    }
}

class MotorCycle extends BiCycle {
    @Override
    String define_me() {
        return "a cycle with an engine.";
    }

    MotorCycle() {
        // Calls the current class's define_me() method
        System.out.println("Hello I am a motorcycle, I am " + define_me());
        
        // Calls the superclass's define_me() method using 'super'
        String temp = super.define_me(); 
        
        System.out.println("My ancestor is a cycle who is " + temp);
    }
}

public class Solution {
    public static void main(String []args) {
        MotorCycle M = new MotorCycle();
    }
}
