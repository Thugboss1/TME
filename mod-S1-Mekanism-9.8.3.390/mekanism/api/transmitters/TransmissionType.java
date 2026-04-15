// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api.transmitters;

import net.minecraft.util.text.translation.I18n;
import net.minecraft.tileentity.TileEntity;

public enum TransmissionType
{
    ENERGY("EnergyNetwork", "Energy"), 
    FLUID("FluidNetwork", "Fluids"), 
    GAS("GasNetwork", "Gases"), 
    ITEM("InventoryNetwork", "Items"), 
    HEAT("HeatNetwork", "Heat");
    
    private String name;
    private String transmission;
    
    private TransmissionType(final String n, final String t) {
        this.name = n;
        this.transmission = t;
    }
    
    public static boolean checkTransmissionType(final ITransmitter sideTile, final TransmissionType type) {
        return type.checkTransmissionType(sideTile);
    }
    
    public static boolean checkTransmissionType(final TileEntity tile1, final TransmissionType type) {
        return checkTransmissionType(tile1, type, null);
    }
    
    public static boolean checkTransmissionType(final TileEntity tile1, final TransmissionType type, final TileEntity tile2) {
        return type.checkTransmissionType(tile1, tile2);
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getTransmission() {
        return this.transmission;
    }
    
    public String localize() {
        return I18n.func_74838_a(this.getTranslationKey());
    }
    
    public String getTranslationKey() {
        return "transmission." + this.getTransmission();
    }
    
    public boolean checkTransmissionType(final ITransmitter transmitter) {
        return transmitter.getTransmissionType() == this;
    }
    
    public boolean checkTransmissionType(final TileEntity sideTile, final TileEntity currentTile) {
        return sideTile instanceof ITransmitter && ((ITransmitter)sideTile).getTransmissionType() == this;
    }
}
