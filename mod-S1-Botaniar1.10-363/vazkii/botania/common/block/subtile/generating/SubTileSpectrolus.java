// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.generating;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import java.awt.Color;
import vazkii.botania.api.subtile.RadiusDescriptor;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.WorldServer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import vazkii.botania.api.subtile.SubTileGenerating;

public class SubTileSpectrolus extends SubTileGenerating
{
    private static final String TAG_NEXT_COLOR = "nextColor";
    private static final int RANGE = 1;
    int nextColor;
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.supertile.func_145831_w().field_72995_K) {
            return;
        }
        final Item wool = Item.func_150898_a(Blocks.field_150325_L);
        final List<EntityItem> items = this.supertile.func_145831_w().func_72872_a((Class)EntityItem.class, new AxisAlignedBB(this.supertile.func_174877_v().func_177982_a(-1, -1, -1), this.supertile.func_174877_v().func_177982_a(2, 2, 2)));
        final int slowdown = this.getSlowdownFactor();
        for (final EntityItem item : items) {
            final ItemStack stack = item.func_92059_d();
            if (!stack.func_190926_b() && stack.func_77973_b() == wool && !item.field_70128_L && item.field_70292_b >= slowdown) {
                final int meta = stack.func_77952_i();
                if (meta == this.nextColor) {
                    this.mana = Math.min(this.getMaxMana(), this.mana + 2400);
                    this.nextColor = ((this.nextColor == 15) ? 0 : (this.nextColor + 1));
                    this.sync();
                    ((WorldServer)this.supertile.func_145831_w()).func_180505_a(EnumParticleTypes.ITEM_CRACK, false, item.field_70165_t, item.field_70163_u, item.field_70161_v, 20, 0.1, 0.1, 0.1, 0.05, new int[] { Item.func_150891_b(stack.func_77973_b()), stack.func_77952_i() });
                }
                item.func_70106_y();
            }
        }
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Square(this.toBlockPos(), 1);
    }
    
    @Override
    public int getMaxMana() {
        return 16000;
    }
    
    @Override
    public int getColor() {
        return Color.HSBtoRGB(this.ticksExisted / 100.0f, 1.0f, 1.0f);
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.spectrolus;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderHUD(final Minecraft mc, final ScaledResolution res) {
        super.renderHUD(mc, res);
        final ItemStack stack = new ItemStack(Blocks.field_150325_L, 1, this.nextColor);
        final int color = this.getColor();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        if (!stack.func_190926_b()) {
            final String stackName = stack.func_82833_r();
            final int width = 16 + mc.field_71466_p.func_78256_a(stackName) / 2;
            final int x = res.func_78326_a() / 2 - width;
            final int y = res.func_78328_b() / 2 + 30;
            mc.field_71466_p.func_175063_a(stackName, (float)(x + 20), (float)(y + 5), color);
            RenderHelper.func_74520_c();
            mc.func_175599_af().func_180450_b(stack, x, y);
            RenderHelper.func_74518_a();
        }
        GlStateManager.func_179140_f();
        GlStateManager.func_179084_k();
    }
    
    @Override
    public void writeToPacketNBT(final NBTTagCompound cmp) {
        super.writeToPacketNBT(cmp);
        cmp.func_74768_a("nextColor", this.nextColor);
    }
    
    @Override
    public void readFromPacketNBT(final NBTTagCompound cmp) {
        super.readFromPacketNBT(cmp);
        this.nextColor = cmp.func_74762_e("nextColor");
    }
}
