// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.render;

import java.util.HashMap;
import blusunrize.immersiveengineering.common.items.IEItemInterfaces;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBiped;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.client.renderer.GlStateManager;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import org.apache.commons.lang3.tuple.Pair;
import java.util.UUID;
import java.util.Map;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

public class IEBipedLayerRenderer implements LayerRenderer<EntityLivingBase>
{
    public static boolean rendersAssigned;
    public static Map<UUID, Pair<ItemStack, Integer>> POWERPACK_PLAYERS;
    
    public void func_177141_a(final EntityLivingBase living, final float limbSwing, final float prevLimbSwing, final float partialTicks, final float rotation, final float yaw, final float pitch, final float scale) {
        if (!living.func_184582_a(EntityEquipmentSlot.HEAD).func_190926_b() && ItemNBTHelper.hasKey(living.func_184582_a(EntityEquipmentSlot.HEAD), "IE:Earmuffs")) {
            final ItemStack earmuffs = ItemNBTHelper.getItemStack(living.func_184582_a(EntityEquipmentSlot.HEAD), "IE:Earmuffs");
            if (!earmuffs.func_190926_b()) {
                GlStateManager.func_179094_E();
                final ModelBiped model = IEContent.itemEarmuffs.getArmorModel(living, earmuffs, EntityEquipmentSlot.HEAD, (ModelBiped)null);
                ClientUtils.bindTexture(IEContent.itemEarmuffs.getArmorTexture(earmuffs, (Entity)living, EntityEquipmentSlot.HEAD, "overlay"));
                model.func_78088_a((Entity)living, limbSwing, prevLimbSwing, rotation, yaw, pitch, scale);
                final int colour = ((IEItemInterfaces.IColouredItem)earmuffs.func_77973_b()).getColourForIEItem(earmuffs, 0);
                GlStateManager.func_179124_c((colour >> 16 & 0xFF) / 255.0f, (colour >> 8 & 0xFF) / 255.0f, (colour & 0xFF) / 255.0f);
                ClientUtils.bindTexture(IEContent.itemEarmuffs.getArmorTexture(earmuffs, (Entity)living, EntityEquipmentSlot.HEAD, (String)null));
                model.func_78088_a((Entity)living, limbSwing, prevLimbSwing, rotation, yaw, pitch, scale);
                GlStateManager.func_179121_F();
            }
        }
        if (!living.func_184582_a(EntityEquipmentSlot.CHEST).func_190926_b() && ItemNBTHelper.hasKey(living.func_184582_a(EntityEquipmentSlot.CHEST), "IE:Powerpack")) {
            final ItemStack powerpack = ItemNBTHelper.getItemStack(living.func_184582_a(EntityEquipmentSlot.CHEST), "IE:Powerpack");
            addWornPowerpack(living, powerpack);
        }
        if (IEBipedLayerRenderer.POWERPACK_PLAYERS.containsKey(living.func_110124_au())) {
            final Pair<ItemStack, Integer> entry = IEBipedLayerRenderer.POWERPACK_PLAYERS.get(living.func_110124_au());
            this.renderPowerpack((ItemStack)entry.getLeft(), living, limbSwing, prevLimbSwing, partialTicks, rotation, yaw, pitch, scale);
            final int time = (int)entry.getValue() - 1;
            if (time <= 0) {
                IEBipedLayerRenderer.POWERPACK_PLAYERS.remove(living.func_110124_au());
            }
            else {
                IEBipedLayerRenderer.POWERPACK_PLAYERS.put(living.func_110124_au(), (Pair<ItemStack, Integer>)Pair.of(entry.getLeft(), (Object)time));
            }
        }
    }
    
    public static void addWornPowerpack(final EntityLivingBase living, final ItemStack powerpack) {
        IEBipedLayerRenderer.POWERPACK_PLAYERS.put(living.func_110124_au(), (Pair<ItemStack, Integer>)Pair.of((Object)powerpack, (Object)5));
    }
    
    private void renderPowerpack(final ItemStack powerpack, final EntityLivingBase living, final float limbSwing, final float prevLimbSwing, final float partialTicks, final float rotation, final float yaw, final float pitch, final float scale) {
        if (!powerpack.func_190926_b()) {
            GlStateManager.func_179094_E();
            final ModelBiped model = IEContent.itemPowerpack.getArmorModel(living, powerpack, EntityEquipmentSlot.CHEST, (ModelBiped)null);
            ClientUtils.bindTexture(IEContent.itemPowerpack.getArmorTexture(powerpack, (Entity)living, EntityEquipmentSlot.CHEST, (String)null));
            model.func_78088_a((Entity)living, limbSwing, prevLimbSwing, rotation, yaw, pitch, scale);
            GlStateManager.func_179121_F();
        }
    }
    
    public boolean func_177142_b() {
        return false;
    }
    
    static {
        IEBipedLayerRenderer.rendersAssigned = false;
        IEBipedLayerRenderer.POWERPACK_PLAYERS = new HashMap<UUID, Pair<ItemStack, Integer>>();
    }
}
