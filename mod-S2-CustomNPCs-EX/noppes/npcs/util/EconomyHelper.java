// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.util;

import org.apache.logging.log4j.LogManager;
import org.rhino.economy.mod.EconomyMod;
import org.rhino.economy.mod.common.account.Account;
import net.minecraft.entity.player.EntityPlayer;
import org.apache.logging.log4j.Logger;

public final class EconomyHelper
{
    public static final Logger logger;
    
    public static Account getAccount(final EntityPlayer player) {
        return getAccount(player.func_70005_c_());
    }
    
    public static Account getAccount(final String name) {
        return EconomyMod.getProxy().getAccountManager().getAccount(name);
    }
    
    public static Logger getLogger() {
        return EconomyHelper.logger;
    }
    
    static {
        logger = LogManager.getLogger("Trader");
    }
}
