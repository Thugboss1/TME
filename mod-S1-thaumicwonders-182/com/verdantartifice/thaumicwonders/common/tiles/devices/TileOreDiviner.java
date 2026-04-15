// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.tiles.devices;

import java.util.HashMap;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import com.verdantartifice.thaumicwonders.common.misc.OreHelper;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.client.fx.FXDispatcher;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import java.awt.Color;
import java.util.Map;
import net.minecraft.util.ITickable;
import com.verdantartifice.thaumicwonders.common.tiles.base.TileTW;

public class TileOreDiviner extends TileTW implements ITickable
{
    public static final int SCAN_RANGE = 20;
    protected static final Map<String, Color> ORE_COLORS;
    protected static final Color DEFAULT_ORE_COLOR;
    protected boolean active;
    protected BlockPos target;
    protected ItemStack searchStack;
    protected int counter;
    
    public TileOreDiviner() {
        this.active = false;
        this.target = null;
        this.searchStack = null;
        this.counter = -1;
    }
    
    public void setTarget(@Nullable final BlockPos newTarget) {
        this.target = newTarget;
        this.counter = 0;
    }
    
    public ItemStack getSearchStack() {
        return this.active ? this.searchStack : ItemStack.field_190927_a;
    }
    
    public void setSearchStack(final ItemStack stack) {
        this.searchStack = ((stack == null) ? null : stack.func_77946_l());
        this.active = (this.searchStack != null && !this.searchStack.func_190926_b());
        this.func_70296_d();
        this.syncTile(false);
    }
    
    @Override
    protected void readFromTileNBT(final NBTTagCompound compound) {
        this.active = compound.func_74767_n("active");
        this.searchStack = new ItemStack(compound.func_74775_l("searchStack"));
    }
    
    @Override
    protected NBTTagCompound writeToTileNBT(final NBTTagCompound compound) {
        compound.func_74757_a("active", this.active);
        compound.func_74782_a("searchStack", (NBTBase)this.searchStack.func_77955_b(new NBTTagCompound()));
        return super.writeToTileNBT(compound);
    }
    
    public void onLoad() {
        this.setSearchStack(ItemStack.field_190927_a);
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K && this.active && this.target != null && this.counter % 44 == 0) {
            this.renderPing(this.target);
        }
        if (this.field_145850_b.field_72995_K && this.active && this.counter % 5 == 0) {
            FXDispatcher.INSTANCE.visSparkle(this.field_174879_c.func_177958_n() + this.field_145850_b.field_73012_v.nextInt(3) - this.field_145850_b.field_73012_v.nextInt(3), this.field_174879_c.func_177956_o() + this.field_145850_b.field_73012_v.nextInt(3), this.field_174879_c.func_177952_p() + this.field_145850_b.field_73012_v.nextInt(3) - this.field_145850_b.field_73012_v.nextInt(3), this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p(), Aspect.MAGIC.getColor());
        }
        ++this.counter;
    }
    
    @SideOnly(Side.CLIENT)
    protected void renderPing(final BlockPos pos) {
        final Color color = this.getOreColor(pos);
        final float r = color.getRed() / 255.0f;
        final float g = color.getGreen() / 255.0f;
        final float b = color.getBlue() / 255.0f;
        final float colorAvg = (r + g + b) / 3.0f;
        final FXDispatcher.GenPart part = new FXDispatcher.GenPart();
        part.age = 44;
        part.redStart = r;
        part.redEnd = r;
        part.greenStart = g;
        part.greenEnd = g;
        part.blueStart = b;
        part.blueEnd = b;
        part.alpha = new float[] { 0.0f, 1.0f, 0.8f, 0.0f };
        part.loop = true;
        part.partStart = 240;
        part.partNum = 15;
        part.partInc = 1;
        part.scale = new float[] { 9.0f };
        part.layer = ((colorAvg < 0.25f) ? 3 : 2);
        part.grid = 16;
        FXDispatcher.INSTANCE.drawGenericParticles(this.target.func_177958_n() + 0.5, this.target.func_177956_o() + 0.5, this.target.func_177952_p() + 0.5, 0.0, 0.0, 0.0, part);
    }
    
    protected Color getOreColor(final BlockPos targetPos) {
        ItemStack stack = ItemStack.field_190927_a;
        final IBlockState state = this.field_145850_b.func_180495_p(targetPos);
        if (state.func_177230_c() != Blocks.field_150350_a && state.func_177230_c() != Blocks.field_150357_h) {
            final Item item = Item.func_150898_a(state.func_177230_c());
            stack = new ItemStack(item, 1, item.func_77614_k() ? state.func_177230_c().func_176201_c(state) : 0);
        }
        if (stack.func_190926_b() || stack.func_77973_b() == null) {
            return TileOreDiviner.DEFAULT_ORE_COLOR;
        }
        for (String oreName : OreHelper.getOreNames(stack)) {
            if (oreName != null) {
                oreName = oreName.toUpperCase();
                for (final String key : TileOreDiviner.ORE_COLORS.keySet()) {
                    if (oreName.contains(key)) {
                        return TileOreDiviner.ORE_COLORS.getOrDefault(key, TileOreDiviner.DEFAULT_ORE_COLOR);
                    }
                }
            }
        }
        return TileOreDiviner.DEFAULT_ORE_COLOR;
    }
    
    static {
        ORE_COLORS = new HashMap<String, Color>();
        DEFAULT_ORE_COLOR = new Color(12632256);
        TileOreDiviner.ORE_COLORS.put("IRON", new Color(14200723));
        TileOreDiviner.ORE_COLORS.put("COAL", new Color(1052688));
        TileOreDiviner.ORE_COLORS.put("REDSTONE", new Color(16711680));
        TileOreDiviner.ORE_COLORS.put("GOLD", new Color(16576075));
        TileOreDiviner.ORE_COLORS.put("LAPIS", new Color(1328572));
        TileOreDiviner.ORE_COLORS.put("DIAMOND", new Color(6155509));
        TileOreDiviner.ORE_COLORS.put("EMERALD", new Color(1564002));
        TileOreDiviner.ORE_COLORS.put("QUARTZ", new Color(15064789));
        TileOreDiviner.ORE_COLORS.put("SILVER", new Color(14342653));
        TileOreDiviner.ORE_COLORS.put("LEAD", new Color(7039851));
        TileOreDiviner.ORE_COLORS.put("TIN", new Color(15724539));
        TileOreDiviner.ORE_COLORS.put("COPPER", new Color(16620629));
        TileOreDiviner.ORE_COLORS.put("AMBER", new Color(16626469));
        TileOreDiviner.ORE_COLORS.put("CINNABAR", new Color(10159368));
    }
}
