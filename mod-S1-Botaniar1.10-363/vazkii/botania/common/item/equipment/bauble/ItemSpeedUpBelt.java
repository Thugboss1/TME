// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class ItemSpeedUpBelt extends ItemTravelBelt
{
    private static final ResourceLocation texture;
    private static final String TAG_SPEED = "speed";
    private static final String TAG_OLD_X = "oldX";
    private static final String TAG_OLD_Y = "oldY";
    private static final String TAG_OLD_Z = "oldZ";
    
    public ItemSpeedUpBelt() {
        super("speedUpBelt", 0.0f, 0.2f, 2.0f);
    }
    
    public ResourceLocation getRenderTexture() {
        return ItemSpeedUpBelt.texture;
    }
    
    @Override
    public float getSpeed(final ItemStack stack) {
        return ItemNBTHelper.getFloat(stack, "speed", 0.0f);
    }
    
    @Override
    public void onMovedTick(final ItemStack stack, final EntityPlayer player) {
        final float speed = this.getSpeed(stack);
        final float newspeed = Math.min(0.25f, speed + 3.5E-4f);
        ItemNBTHelper.setFloat(stack, "speed", newspeed);
        this.commitPositionAndCompare(stack, player);
    }
    
    @Override
    public void onNotMovingTick(final ItemStack stack, final EntityPlayer player) {
        if (!this.commitPositionAndCompare(stack, player)) {
            ItemNBTHelper.setFloat(stack, "speed", 0.0f);
        }
    }
    
    public boolean commitPositionAndCompare(final ItemStack stack, final EntityPlayer player) {
        final double oldX = ItemNBTHelper.getDouble(stack, "oldX", 0.0);
        final double oldY = ItemNBTHelper.getDouble(stack, "oldY", 0.0);
        final double oldZ = ItemNBTHelper.getDouble(stack, "oldZ", 0.0);
        ItemNBTHelper.setDouble(stack, "oldX", player.field_70165_t);
        ItemNBTHelper.setDouble(stack, "oldY", player.field_70163_u);
        ItemNBTHelper.setDouble(stack, "oldZ", player.field_70161_v);
        return Math.abs(oldX - player.field_70165_t) > 0.001 || Math.abs(oldY - player.field_70163_u) > 0.001 || Math.abs(oldZ - player.field_70161_v) > 0.001;
    }
    
    static {
        texture = new ResourceLocation("botania:textures/model/belt_speed.png");
    }
}
