// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.hud.element;

import java.util.List;
import WayofTime.bloodmagic.item.sigil.ItemSigilHolding;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import net.minecraft.util.EnumHand;
import net.minecraft.client.Minecraft;
import net.minecraft.tileentity.TileEntity;

public abstract class ElementDivinedInformation<T extends TileEntity> extends ElementTileInformation<T>
{
    private final boolean simple;
    
    public ElementDivinedInformation(final int lines, final boolean simple, final Class<T> tileClass) {
        super(100, lines, tileClass);
        this.simple = simple;
    }
    
    @Override
    public boolean shouldRender(final Minecraft minecraft) {
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        ItemStack sigilStack = player.func_184586_b(EnumHand.MAIN_HAND);
        boolean flag = false;
        if (this.simple) {
            flag = (sigilStack.func_77973_b() == RegistrarBloodMagicItems.SIGIL_DIVINATION || sigilStack.func_77973_b() == RegistrarBloodMagicItems.SIGIL_SEER || this.isFlagSigilHolding(sigilStack, true));
            if (!flag) {
                sigilStack = player.func_184586_b(EnumHand.OFF_HAND);
                flag = (sigilStack.func_77973_b() == RegistrarBloodMagicItems.SIGIL_DIVINATION || sigilStack.func_77973_b() == RegistrarBloodMagicItems.SIGIL_SEER || this.isFlagSigilHolding(sigilStack, true));
            }
        }
        else {
            flag = (sigilStack.func_77973_b() == RegistrarBloodMagicItems.SIGIL_SEER || this.isFlagSigilHolding(sigilStack, false));
            if (!flag) {
                sigilStack = player.func_184586_b(EnumHand.OFF_HAND);
                flag = (sigilStack.func_77973_b() == RegistrarBloodMagicItems.SIGIL_SEER || this.isFlagSigilHolding(sigilStack, false));
            }
        }
        return super.shouldRender(minecraft) && flag;
    }
    
    private boolean isFlagSigilHolding(final ItemStack sigilStack, final boolean simple) {
        if (sigilStack.func_77973_b() instanceof ItemSigilHolding) {
            final List<ItemStack> internalInv = ItemSigilHolding.getInternalInventory(sigilStack);
            final int currentSlot = ItemSigilHolding.getCurrentItemOrdinal(sigilStack);
            if (internalInv != null && !internalInv.get(currentSlot).func_190926_b()) {
                return (internalInv.get(currentSlot).func_77973_b() == RegistrarBloodMagicItems.SIGIL_SEER && !simple) || (internalInv.get(currentSlot).func_77973_b() == RegistrarBloodMagicItems.SIGIL_DIVINATION && simple);
            }
        }
        return false;
    }
}
