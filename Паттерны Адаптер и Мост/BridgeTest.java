public class BridgeTest {
    public static void main(String args[]){
        AdvancedRemoteControl remoteControlForTV = new AdvancedRemoteControl(new TV());

        AdvancedRemoteControl remoteControlForRadio = new AdvancedRemoteControl(new Radio());

        remoteControlForRadio.togglePower();
        remoteControlForTV.togglePower();

        remoteControlForRadio.mute();
        remoteControlForTV.volumeUp();

        remoteControlForRadio.togglePower();
        remoteControlForTV.togglePower();
    }
}


interface Device{
    boolean isEnabled();
    int currentVolume();

    void enable();

    void disable();

    void setVolume(int value);
}


abstract class RemoteControl{
    Device device;

    public RemoteControl(Device device){
        this.device = device;
    }

    abstract public void togglePower();

    abstract public void volumeUp();
}


class AdvancedRemoteControl extends RemoteControl{

    public AdvancedRemoteControl(Device device) {
        super(device);
    }

    @Override
    public void togglePower(){
        if(device.isEnabled()){
            device.disable();
        }else{
            device.enable();
        }
    }

    @Override
    public void volumeUp(){
        device.setVolume(device.currentVolume() + 1);
    }

    public void mute(){
        device.setVolume(0);
    }
}


class TV implements Device{
    private boolean enabled;
    private int volume;

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public int currentVolume(){
        return volume;
    }

    @Override
    public void disable(){
        this.enabled = false;
        System.err.println("TV выключено");
    }

    @Override
    public void enable(){
        this.enabled = true;
        System.err.println("TV включено");
    }

    @Override
    public void setVolume(int value){
        this.volume = value;
        System.err.println("Громкость звука TV: " + this.volume);
    }
}

class Radio implements Device{
    private boolean enabled;
    private int volume;

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public int currentVolume(){
        return volume;
    }

    @Override
    public void disable(){
        this.enabled = false;
        System.err.println("Радио выключено");
    }

    @Override
    public void enable(){
        this.enabled = true;
        System.err.println("Радио включено");
    }

    @Override
    public void setVolume(int value){
        this.volume = value;
        System.err.println("Громкость звука радио: " + volume);
    }
}
