// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.ritual;

import WayofTime.bloodmagic.core.data.SoulNetwork;
import net.minecraft.world.World;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import java.util.Locale;
import WayofTime.bloodmagic.ritual.Ritual;

public abstract class RitualBloodArsenal extends Ritual
{
    private int refreshTime;
    private int refreshCost;
    
    public RitualBloodArsenal(final String name, final int crystalLevel, final int activationCost, final int refreshTime, final int refreshCost) {
        super("ritual" + name, crystalLevel, activationCost, "ritual.bloodarsenal." + name.toLowerCase(Locale.ENGLISH) + "_ritual");
        this.refreshTime = refreshTime;
        this.refreshCost = refreshCost;
    }
    
    public RitualBloodArsenal(final String name, final int crystalLevel, final int activationCost) {
        this(name, crystalLevel, activationCost, 0, 0);
    }
    
    public boolean activateRitual(final IMasterRitualStone masterRitualStone, final EntityPlayer player, final UUID owner) {
        final World world = masterRitualStone.getWorldObj();
        final SoulNetwork soulNetwork = masterRitualStone.getOwnerNetwork();
        return this.activateRitual(masterRitualStone, player, world, soulNetwork);
    }
    
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        final SoulNetwork soulNetwork = masterRitualStone.getOwnerNetwork();
        this.performRitual(masterRitualStone, world, soulNetwork);
    }
    
    public boolean activateRitual(final IMasterRitualStone masterRitualStone, final EntityPlayer player, final World world, final SoulNetwork network) {
        return false;
    }
    
    public void performRitual(final IMasterRitualStone masterRitualStone, final World world, final SoulNetwork network) {
    }
    
    public int getRefreshTime() {
        return this.refreshTime;
    }
    
    public int getRefreshCost() {
        return this.refreshCost;
    }
}
