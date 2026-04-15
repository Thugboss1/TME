// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.key;

import net.minecraft.item.ItemStack;
import cofh.api.item.IMultiModeItem;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.util.helpers.ItemHelper;
import cofh.core.util.CoreUtils;
import cofh.CoFHCore;

public class KeyBindingItemMultiMode implements IKeyBinding
{
    public static final KeyBindingItemMultiMode INSTANCE;
    
    @Override
    public String getUUID() {
        return "cofh.multimode";
    }
    
    @Override
    public int getKey() {
        return CoFHCore.proxy.getKeyBind(this.getUUID());
    }
    
    @Override
    public boolean hasServerSide() {
        return true;
    }
    
    @Override
    public boolean keyPressClient() {
        final EntityPlayer player = CoreUtils.getClientPlayer();
        return player != null && ItemHelper.isPlayerHoldingMultiModeItem(player);
    }
    
    @Override
    public boolean keyPressServer(final EntityPlayer player) {
        if (ItemHelper.isPlayerHoldingMultiModeItem(player) && ItemHelper.incrHeldMultiModeItemState(player)) {
            final ItemStack heldItem = ItemHelper.getHeldMultiModeStack(player);
            ((IMultiModeItem)heldItem.func_77973_b()).onModeChange(player, heldItem);
            return true;
        }
        return false;
    }
    
    static {
        INSTANCE = new KeyBindingItemMultiMode();
    }
}
