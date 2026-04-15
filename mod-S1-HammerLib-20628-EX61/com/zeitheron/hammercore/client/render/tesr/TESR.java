// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.render.tesr;

import net.minecraft.world.World;
import com.zeitheron.hammercore.client.utils.RenderBlocks;
import com.zeitheron.hammercore.tile.TileSyncable;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.client.utils.DestroyStageTexture;
import net.minecraft.util.math.RayTraceResult;
import org.lwjgl.opengl.GL11;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.Block;
import com.zeitheron.hammercore.client.render.item.ItemRenderingHandler;
import net.minecraft.item.Item;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.client.render.item.IItemRender;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;

public abstract class TESR<T extends TileEntity> extends TileEntitySpecialRenderer<T> implements IItemRender
{
    protected float destroyProgress;
    protected Minecraft mc;
    
    public TESR() {
        this.mc = Minecraft.func_71410_x();
    }
    
    public void bindTo(final Class<? extends T> tileClass) {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)tileClass, (TileEntitySpecialRenderer)this);
    }
    
    public void bindTo(final Item item) {
        ItemRenderingHandler.INSTANCE.bindItemRender(item, this);
    }
    
    public void bindTo(final Block block) {
        this.bindTo(Item.func_150898_a(block));
    }
    
    public void bindTo(final Class<? extends T> tileClass, final Block block) {
        this.bindTo(tileClass);
        this.bindTo(block);
    }
    
    protected void translateFromOrientation(final double x, final double y, final double z, final EnumFacing facing) {
        final int orientation = facing.ordinal();
        if (orientation == 0) {
            GL11.glTranslated(x + 0.5, y + 1.0, z + 0.5);
            GL11.glRotated(180.0, 1.0, 0.0, 0.0);
        }
        else if (orientation == 1) {
            GL11.glTranslated(x + 0.5, y, z + 0.5);
        }
        else if (orientation == 2) {
            GL11.glTranslated(x + 0.5, y + 0.5, z + 1.0);
            GL11.glRotatef(-90.0f, 1.0f, 0.0f, 0.0f);
        }
        else if (orientation == 3) {
            GL11.glTranslated(x + 0.5, y + 0.5, z);
            GL11.glRotatef(90.0f, 1.0f, 0.0f, 0.0f);
        }
        else if (orientation == 4) {
            GL11.glTranslated(x + 1.0, y + 0.5, z + 0.5);
            GL11.glRotatef(90.0f, 0.0f, 0.0f, 1.0f);
        }
        else if (orientation == 5) {
            GL11.glTranslated(x, y + 0.5, z + 0.5);
            GL11.glRotatef(-90.0f, 0.0f, 0.0f, 1.0f);
        }
    }
    
    public final void func_192841_a(final T te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        try {
            ResourceLocation destroy = null;
            final RayTraceResult over = this.mc.field_71476_x;
            this.destroyProgress = 0.0f;
            if (over != null && over.field_72313_a == RayTraceResult.Type.BLOCK && over.func_178782_a().equals((Object)te.func_174877_v())) {
                final float field_78770_f = Minecraft.func_71410_x().field_71442_b.field_78770_f;
                this.destroyProgress = field_78770_f;
                final float progress = field_78770_f;
                if (progress > 0.0f) {
                    destroy = DestroyStageTexture.getByProgress(progress);
                }
            }
            this.renderBase(te, null, x, y, z, destroy, alpha);
            this.renderTileEntityAt(te, x, y, z, partialTicks, destroy, alpha);
        }
        catch (final Throwable err) {
            err.printStackTrace();
        }
    }
    
    public final void renderTileEntityFast(final T te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float partial, final BufferBuilder buffer) {
        ResourceLocation destroy = null;
        final RayTraceResult over = this.mc.field_71476_x;
        if (over != null && over.field_72313_a == RayTraceResult.Type.BLOCK && over.func_178782_a().equals((Object)te.func_174877_v())) {
            final float progress = Minecraft.func_71410_x().field_71442_b.field_78770_f;
            if (progress > 0.0f) {
                destroy = DestroyStageTexture.getByProgress(progress);
            }
        }
        this.renderTileEntityFast(te, x, y, z, partialTicks, destroy, buffer);
    }
    
    public boolean canRenderFromNbt() {
        return false;
    }
    
    public void renderFromNBT(@Nonnull final NBTTagCompound nbt, final double x, final double y, final double z, final float partialTicks, @Nullable final ResourceLocation destroyStage) {
    }
    
    public void renderFromNBTFast(@Nonnull final NBTTagCompound nbt, final double x, final double y, final double z, final float partialTicks, @Nullable final ResourceLocation destroyStage, final BufferBuilder buffer) {
    }
    
    public void renderTileEntityAt(@Nonnull final T te, final double x, final double y, final double z, final float partialTicks, @Nullable final ResourceLocation destroyStage, final float alpha) {
        if (this.canRenderFromNbt()) {
            this.renderFromNBT(getNBTFromTile(te), x, y, z, partialTicks, destroyStage);
        }
    }
    
    public void renderTileEntityFast(@Nonnull final T te, final double x, final double y, final double z, final float partialTicks, @Nullable final ResourceLocation destroyStage, final BufferBuilder buffer) {
        if (this.canRenderFromNbt()) {
            this.renderFromNBTFast(getNBTFromTile(te), x, y, z, partialTicks, destroyStage, buffer);
        }
    }
    
    public void renderItem(final ItemStack item) {
        this.renderBase(null, item, 0.0, 0.0, 0.0, null, 1.0f);
        if (this.canRenderFromNbt()) {
            final NBTTagCompound nbt = getNBTFromItemStack(item);
            if (nbt != null) {
                this.renderFromNBT(nbt, 0.0, 0.0, 0.0, 0.0f, null);
            }
        }
    }
    
    public void renderBase(@Nullable final T tile, @Nullable final ItemStack stack, final double x, final double y, final double z, @Nullable final ResourceLocation destroyStage, final float alpha) {
    }
    
    public static NBTTagCompound getNBTFromTile(final TileEntity tile) {
        if (tile instanceof TileSyncable) {
            final NBTTagCompound nbt = new NBTTagCompound();
            ((TileSyncable)tile).writeNBT(nbt);
            return nbt;
        }
        return tile.serializeNBT();
    }
    
    @Nullable
    public static NBTTagCompound getNBTFromItemStack(final ItemStack stack) {
        NBTTagCompound tags = stack.func_77978_p();
        if (tags != null) {
            tags = tags.func_74775_l("BlockEntityTag");
        }
        if (tags != null && !tags.func_82582_d()) {
            return tags.func_74775_l("Tags");
        }
        return null;
    }
    
    protected int getBrightnessForRB(final T te, final RenderBlocks rb) {
        return (te != null) ? rb.setLighting(te.func_145831_w(), te.func_174877_v()) : rb.setLighting((World)Minecraft.func_71410_x().field_71441_e, Minecraft.func_71410_x().field_71439_g.func_180425_c());
    }
}
