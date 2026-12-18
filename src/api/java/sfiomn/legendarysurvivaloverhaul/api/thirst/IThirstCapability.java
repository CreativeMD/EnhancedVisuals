package sfiomn.legendarysurvivaloverhaul.api.thirst;

public interface IThirstCapability {
    public float getThirstExhaustion();
    
    public int getHydrationLevel();
    
    public float getSaturationLevel();
    
    public int getTickTimer();
    
    public int getThirstDamageTickTimer();
    
    public int getThirstDamageCounter();
    
    public void setExhaustion(float exhaustion);
    
    public void setHydrationLevel(int thirst);
    
    public void setSaturation(float saturation);
    
    public void setTickTimer(int ticktimer);
    
    public void setThirstDamageTickTimer(int ticktimer);
    
    public void setThirstDamageCounter(int damagecounter);
    
    public void addThirstExhaustion(float exhaustion);
    
    public void addHydrationLevel(int thirst);
    
    public void addSaturationLevel(float saturation);
    
    public void addTickTimer(int ticktimer);
    
    public void addThirstDamageTickTimer(int ticktimer);
    
    public void addThirstDamageCounter(int damagecounter);
    
    /** Check whether the hydration level is at maximum or not
     * <br>
     * 
     * @return boolean hydration is at maximum */
    public boolean isHydrationLevelAtMax();
    
    /** Check if the blur warning has been shown
     * 
     * @return boolean blur warning has been shown */
    public boolean hasShownBlurWarning();
    
    /** Set whether the blur warning has been shown
     * 
     * @param shown
     *            whether the warning has been shown */
    public void setShownBlurWarning(boolean shown);
    
    /** (Don't use this!) <br>
     * Checks if the capability needs an update
     * 
     * @return boolean has thirst changed */
    public boolean isDirty();
    
    /** (Don't use this!) <br>
     * Sets the capability as updated */
    public void setClean();
    
    /** Force the synchronization server - client
     * of the thirst capability */
    public void setDirty();
    
    /** (Don't use this!) <br>
     * Gets the current tick of the packet timer
     * 
     * @return int packetTimer */
    public int getPacketTimer();
}