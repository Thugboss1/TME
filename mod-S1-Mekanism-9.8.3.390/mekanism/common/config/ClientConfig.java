// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.config;

import io.netty.buffer.ByteBuf;
import mekanism.common.config.options.IntOption;
import mekanism.common.config.options.DoubleOption;
import mekanism.common.config.options.BooleanOption;

public class ClientConfig extends BaseConfig
{
    public final BooleanOption enablePlayerSounds;
    public final BooleanOption enableMachineSounds;
    public final BooleanOption holidays;
    public final DoubleOption baseSoundVolume;
    public final BooleanOption machineEffects;
    public final BooleanOption enableAmbientLighting;
    public final IntOption ambientLightingLevel;
    public final BooleanOption opaqueTransmitters;
    public final BooleanOption allowConfiguratorModeScroll;
    public final BooleanOption enableMultiblockFormationParticles;
    public final BooleanOption alignHUDLeft;
    
    public ClientConfig() {
        this.enablePlayerSounds = new BooleanOption(this, "client", "EnablePlayerSounds", true, "Play sounds for Jetpack/Gas Mask/Flamethrower (all players).");
        this.enableMachineSounds = new BooleanOption(this, "client", "EnableMachineSounds", true, "If enabled machines play their sounds while running.");
        this.holidays = new BooleanOption(this, "client", "Holidays", true, "Christmas/New Years greetings in chat.");
        this.baseSoundVolume = new DoubleOption(this, "client", "SoundVolume", 1.0, "Adjust Mekanism sounds' base volume. < 1 is softer, higher is louder.");
        this.machineEffects = new BooleanOption(this, "client", "MachineEffects", true, "Show particles when machines active.");
        this.enableAmbientLighting = new BooleanOption(this, "client", "EnableAmbientLighting", true, "Should active machines produce block light.");
        this.ambientLightingLevel = new IntOption(this, "client", "AmbientLightingLevel", 15, "How much light to produce if ambient lighting is enabled.", 1, 15);
        this.opaqueTransmitters = new BooleanOption(this, "client", "OpaqueTransmitterRender", false, "If true, don't render Cables/Pipes/Tubes as transparent and don't render their contents.");
        this.allowConfiguratorModeScroll = new BooleanOption(this, "client", "ConfiguratorModeScroll", true, "Allow sneak+scroll to change Configurator modes.");
        this.enableMultiblockFormationParticles = new BooleanOption(this, "client", "MultiblockFormParticles", true, "Set to false to prevent particle spam when loading multiblocks (notification message will display instead).");
        this.alignHUDLeft = new BooleanOption(this, "client", "AlignHUDLeft", true, "Align HUD with left (if true) or right (if false)");
    }
    
    @Override
    public void write(final ByteBuf config) {
        throw new UnsupportedOperationException("Client config shouldn't be synced");
    }
    
    @Override
    public void read(final ByteBuf config) {
        throw new UnsupportedOperationException("Client config shouldn't be synced");
    }
}
