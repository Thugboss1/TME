// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import baubles.api.BaubleType;
import net.minecraft.item.ItemStack;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.api.item.IBaubleRender;

public class ItemKnockbackBelt extends ItemBaubleModifier implements IBaubleRender
{
    private static final ResourceLocation texture;
    private static ModelBiped model;
    
    public ItemKnockbackBelt() {
        super("knockbackBelt");
    }
    
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.BELT;
    }
    
    @Override
    void fillModifiers(final Multimap<String, AttributeModifier> attributes, final ItemStack stack) {
        if (stack.func_190926_b()) {
            return;
        }
        attributes.put((Object)SharedMonsterAttributes.field_111266_c.func_111108_a(), (Object)new AttributeModifier(ItemBauble.getBaubleUUID(stack), "Knockback Belt", 1.0, 0).func_111168_a(false));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final RenderType type, final float partialTicks) {
        if (type == RenderType.BODY) {
            Minecraft.func_71410_x().field_71446_o.func_110577_a(ItemKnockbackBelt.texture);
            Helper.rotateIfSneaking(player);
            GlStateManager.func_179109_b(0.0f, 0.2f, 0.0f);
            final float s = 0.065625f;
            GlStateManager.func_179152_a(s, s, s);
            if (ItemKnockbackBelt.model == null) {
                ItemKnockbackBelt.model = new ModelBiped();
            }
            ItemKnockbackBelt.model.field_78115_e.func_78785_a(1.0f);
        }
    }
    
    static {
        texture = new ResourceLocation("botania:textures/model/belt_knockback.png");
    }
}
