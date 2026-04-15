// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.config;

import java.util.HashMap;
import javax.annotation.Nullable;
import java.util.Iterator;
import de.teamlapen.vampirism.VampirismMod;
import java.io.File;
import de.teamlapen.lib.lib.config.BalanceValues;
import java.util.Map;

public class Balance
{
    private static final String TAG = "Balance";
    private static final Map<String, BalanceValues> categories;
    public static BalanceLeveling leveling;
    public static BalanceMobProps mobProps;
    public static BalanceVampirePlayer vp;
    public static BalanceHunterPlayer hp;
    public static BalanceVampireActions vpa;
    public static BalanceVampireSkills vps;
    public static BalanceGeneral general;
    public static BalanceVillage village;
    public static BalanceHunterSkills hps;
    public static BalanceHunterActions hpa;
    public static BalanceEntityActions ea;
    
    public static void init(final File configDir, final boolean inDev) {
        final File balanceDir = new File(configDir, "balance");
        Balance.leveling = addBalance(new BalanceLeveling(balanceDir));
        Balance.mobProps = addBalance(new BalanceMobProps(balanceDir));
        Balance.vp = addBalance(new BalanceVampirePlayer(balanceDir));
        Balance.hp = addBalance(new BalanceHunterPlayer(balanceDir));
        Balance.vpa = addBalance(new BalanceVampireActions(balanceDir));
        Balance.general = addBalance(new BalanceGeneral(balanceDir));
        Balance.vps = addBalance(new BalanceVampireSkills(balanceDir));
        Balance.village = addBalance(new BalanceVillage(balanceDir));
        Balance.hps = addBalance(new BalanceHunterSkills(balanceDir));
        Balance.hpa = addBalance(new BalanceHunterActions(balanceDir));
        Balance.ea = addBalance(new BalanceEntityActions(balanceDir));
        if (inDev && Configs.resetConfigurationInDev) {
            resetAndReload(null);
        }
        else {
            loadConfiguration();
        }
        VampirismMod.log.i("Balance", "Loaded balance configuration", new Object[0]);
    }
    
    private static <T extends BalanceValues> T addBalance(final T cat) {
        Balance.categories.put(cat.getName(), cat);
        return cat;
    }
    
    private static void loadConfiguration() {
        for (final BalanceValues values : Balance.categories.values()) {
            values.loadBalance();
        }
    }
    
    public static void onConfigurationChanged() {
        VampirismMod.log.i("Balance", "Reloading changed balance configuration", new Object[0]);
        loadConfiguration();
    }
    
    public static boolean resetAndReload(@Nullable final String category) {
        if (category == null || category.equals("all")) {
            for (final BalanceValues values : Balance.categories.values()) {
                values.resetAndReload();
            }
            return true;
        }
        final BalanceValues values2 = Balance.categories.get(category);
        if (values2 != null) {
            values2.resetAndReload();
            return true;
        }
        return false;
    }
    
    public static Map<String, BalanceValues> getCategories() {
        return Balance.categories;
    }
    
    static {
        categories = new HashMap<String, BalanceValues>();
    }
}
