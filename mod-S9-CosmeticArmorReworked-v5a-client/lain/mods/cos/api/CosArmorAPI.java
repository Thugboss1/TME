// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos.api;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import lain.mods.cos.CosmeticArmorReworked;
import lain.mods.cos.api.inventory.CAStacksBase;
import java.util.UUID;

public class CosArmorAPI
{
    public static CAStacksBase getCAStacks(final UUID uuid) {
        return CosmeticArmorReworked.invMan.getCosArmorInventory(uuid).getStacks();
    }
    
    @SideOnly(Side.CLIENT)
    public static CAStacksBase getCAStacksClient(final UUID uuid) {
        return CosmeticArmorReworked.invMan.getCosArmorInventoryClient(uuid).getStacks();
    }
}
