// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib;

import net.minecraftforge.fml.relauncher.Side;
import com.bloodnbonesgaming.lib.network.NetworkManager;
import com.bloodnbonesgaming.lib.network.MessageConsumer;
import com.bloodnbonesgaming.lib.util.ModManager;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.FMLLog;
import org.apache.logging.log4j.Level;
import java.lang.annotation.Annotation;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.ModContainer;
import com.bloodnbonesgaming.lib.util.LogHelper;

public abstract class BNBGamingMod
{
    protected LogHelper log;
    protected ModContainer mod;
    
    public BNBGamingMod() {
        final Class<? extends BNBGamingMod> clazz = this.getClass();
        if (!clazz.isAnnotationPresent((Class<? extends Annotation>)Mod.class)) {
            FMLLog.log("bnbgaminglib", Level.ERROR, "Subclass of BNBGamingMod does not have @Mod annotation! Things aren't going to work!", new Object[0]);
            return;
        }
        final Mod ann = clazz.getAnnotation(Mod.class);
        this.log = new LogHelper(ann.modid());
        this.mod = Loader.instance().getIndexedModList().get(ann.modid());
        if (this.mod == null) {
            this.log.warn("Unable to retrieve ModContainer from FML! Things aren't going to work!");
        }
        if (!ModManager.registerMod(ann.modid(), this)) {
            this.log.warn("Failed to register with ModManager! Is there an ID conflict?");
        }
        final Mod.CustomProperty[] meta = ann.customProperties();
        if (meta != null) {
            for (final Mod.CustomProperty prop : meta) {
                final String lowerCase = prop.k().toLowerCase();
                switch (lowerCase) {
                    case "messageconsumer": {
                        try {
                            final Class<? extends MessageConsumer> consumerClass = (Class<? extends MessageConsumer>)Class.forName(prop.v());
                            final MessageConsumer consumer = (MessageConsumer)consumerClass.newInstance();
                            NetworkManager.INSTANCE.registerConsumer(Side.SERVER, consumer);
                            NetworkManager.INSTANCE.registerConsumer(Side.CLIENT, consumer);
                        }
                        catch (final Exception e) {
                            BNBGamingLib.libInstance.log.error(String.format("Failed to read messageConsumer property of submod %s!", ann.modid()));
                        }
                        break;
                    }
                    case "clientmessageconsumer": {
                        try {
                            final Class<? extends MessageConsumer> consumerClass = (Class<? extends MessageConsumer>)Class.forName(prop.v());
                            final MessageConsumer consumer = (MessageConsumer)consumerClass.newInstance();
                            NetworkManager.INSTANCE.registerConsumer(Side.CLIENT, consumer);
                        }
                        catch (final Exception e) {
                            BNBGamingLib.libInstance.log.error(String.format("Failed to read clientMessageConsumer property of submod %s!", ann.modid()));
                        }
                        break;
                    }
                    case "servermessageconsumer": {
                        try {
                            final Class<? extends MessageConsumer> consumerClass = (Class<? extends MessageConsumer>)Class.forName(prop.v());
                            final MessageConsumer consumer = (MessageConsumer)consumerClass.newInstance();
                            NetworkManager.INSTANCE.registerConsumer(Side.SERVER, consumer);
                        }
                        catch (final Exception e) {
                            BNBGamingLib.libInstance.log.error(String.format("Failed to read serverMessageConsumer property of submod %s!", ann.modid()));
                        }
                        break;
                    }
                }
            }
        }
    }
    
    public LogHelper getLog() {
        return this.log;
    }
    
    public ModContainer getMod() {
        return this.mod;
    }
    
    public void setLog(final LogHelper log) {
        this.log = log;
    }
    
    public void setMod(final ModContainer mod) {
        this.mod = mod;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof BNBGamingMod)) {
            return false;
        }
        final BNBGamingMod other = (BNBGamingMod)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$log = this.getLog();
        final Object other$log = other.getLog();
        Label_0065: {
            if (this$log == null) {
                if (other$log == null) {
                    break Label_0065;
                }
            }
            else if (this$log.equals(other$log)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$mod = this.getMod();
        final Object other$mod = other.getMod();
        if (this$mod == null) {
            if (other$mod == null) {
                return true;
            }
        }
        else if (this$mod.equals(other$mod)) {
            return true;
        }
        return false;
    }
    
    protected boolean canEqual(final Object other) {
        return other instanceof BNBGamingMod;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $log = this.getLog();
        result = result * 59 + (($log == null) ? 43 : $log.hashCode());
        final Object $mod = this.getMod();
        result = result * 59 + (($mod == null) ? 43 : $mod.hashCode());
        return result;
    }
    
    @Override
    public String toString() {
        return "BNBGamingMod(log=" + this.getLog() + ", mod=" + this.getMod() + ")";
    }
}
