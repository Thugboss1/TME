// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.util.math.Vec3d;
import com.rwtema.extrautils2.lighting.ILight;
import com.rwtema.extrautils2.power.player.PlayerPower;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.backend.model.UV;
import javax.vecmath.Tuple4f;
import com.rwtema.extrautils2.utils.MCTimer;
import javax.vecmath.Vector4f;
import javax.vecmath.Matrix4f;
import java.util.Random;
import java.util.Collection;
import com.rwtema.extrautils2.utils.helpers.QuadHelper;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import com.rwtema.extrautils2.utils.helpers.ColorHelper;
import net.minecraft.entity.EntityLivingBase;
import com.rwtema.extrautils2.backend.model.PassthruModelItem;
import net.minecraft.world.World;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nonnull;
import net.minecraft.item.Item;
import com.rwtema.extrautils2.backend.model.Textures;
import org.lwjgl.util.vector.Vector3f;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.rwtema.extrautils2.power.player.IPlayerPowerCreator;
import com.rwtema.extrautils2.backend.XUItem;

public class ItemSunCrystal extends XUItem
{
    public static IPlayerPowerCreator creator;
    @SideOnly(Side.CLIENT)
    TextureAtlasSprite sprite;
    @SideOnly(Side.CLIENT)
    TextureAtlasSprite sprite2;
    @SideOnly(Side.CLIENT)
    TextureAtlasSprite gradient;
    @SideOnly(Side.CLIENT)
    List<BakedQuad> rays;
    float prevTime;
    @SideOnly(Side.CLIENT)
    Vector3f[] vecs;
    
    public ItemSunCrystal() {
        this.prevTime = -1.0f;
        this.func_77656_e(250);
        this.func_77625_d(1);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerTextures() {
        Textures.register("gradient", "sun_crystal", "sun_crystal2");
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void postTextureRegister() {
        this.sprite = (TextureAtlasSprite)Textures.sprites.get((Object)"sun_crystal");
        this.sprite2 = (TextureAtlasSprite)Textures.sprites.get((Object)"sun_crystal2");
        this.gradient = (TextureAtlasSprite)Textures.sprites.get((Object)"gradient");
    }
    
    @Override
    public void getSubItemsBase(@Nonnull final Item itemIn, final CreativeTabs tab, final List<ItemStack> subItems) {
        subItems.add(new ItemStack(itemIn, 1, 0));
        subItems.add(new ItemStack(itemIn, 1, itemIn.func_77612_l()));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getBaseTexture() {
        return this.sprite;
    }
    
    public boolean onEntityItemUpdate(final EntityItem entityItem) {
        final ItemStack item = entityItem.func_92059_d();
        final int itemDamage = item.func_77952_i();
        if (itemDamage > 0) {
            final World worldObj = entityItem.field_70170_p;
            if (!worldObj.field_73011_w.func_177495_o()) {
                final BlockPos pos = new BlockPos(entityItem.field_70165_t, entityItem.func_174813_aQ().field_72338_b, entityItem.field_70161_v);
                if (!worldObj.func_175678_i(pos)) {
                    return false;
                }
                int i = worldObj.func_175642_b(EnumSkyBlock.SKY, pos) - worldObj.func_175657_ab();
                float f = worldObj.func_72929_e(1.0f);
                final float f2 = (f < 3.1415927f) ? 0.0f : 6.2831855f;
                f += (f2 - f) * 0.2f;
                i = Math.round(i * MathHelper.func_76134_b(f));
                if (i > 0 && (i >= 15 || worldObj.field_73012_v.nextInt(15) < i)) {
                    item.func_77964_b(itemDamage - 1);
                }
            }
        }
        return false;
    }
    
    @Override
    public boolean allowOverride() {
        return false;
    }
    
    @Override
    public int getMaxMetadata() {
        return 0;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addQuads(final PassthruModelItem.ModelLayer model, final ItemStack stack, final World world, final EntityLivingBase entity) {
        model.addSprite(this.sprite);
        final TextureAtlasSprite sprite2 = this.sprite2;
        final int progress = 255 - stack.func_77952_i() * 255 / stack.func_77958_k();
        final int color = ColorHelper.makeAlphaWhite(progress);
        if (this.rays == null) {
            this.rays = new ArrayList<BakedQuad>();
            this.vecs = new Vector3f[] { new Vector3f(1.0f, 0.0f, 0.0f), new Vector3f(0.0f, 1.0f, 0.0f), new Vector3f(0.0f, 0.0f, 1.0f), new Vector3f(1.0f, 0.0f, 0.0f), new Vector3f(0.0f, 1.0f, 0.0f), new Vector3f(0.0f, 0.0f, 1.0f) };
        }
        this.rays.clear();
        final ImmutableList.Builder<BakedQuad> builder = (ImmutableList.Builder<BakedQuad>)ImmutableList.builder();
        builder.add((Object)QuadHelper.buildQuad(DefaultVertexFormats.field_176599_b, TRSRTransformation.identity(), EnumFacing.SOUTH, -1, 0.0f, 0.0f, 0.46875f, sprite2.func_94209_e(), sprite2.func_94210_h(), 0.0f, 1.0f, 0.46875f, sprite2.func_94209_e(), sprite2.func_94206_g(), 1.0f, 1.0f, 0.46875f, sprite2.func_94212_f(), sprite2.func_94206_g(), 1.0f, 0.0f, 0.46875f, sprite2.func_94212_f(), sprite2.func_94210_h(), color, sprite2));
        builder.add((Object)QuadHelper.buildQuad(DefaultVertexFormats.field_176599_b, TRSRTransformation.identity(), EnumFacing.NORTH, -1, 0.0f, 0.0f, 0.53125f, sprite2.func_94209_e(), sprite2.func_94210_h(), 1.0f, 0.0f, 0.53125f, sprite2.func_94212_f(), sprite2.func_94210_h(), 1.0f, 1.0f, 0.53125f, sprite2.func_94212_f(), sprite2.func_94206_g(), 0.0f, 1.0f, 0.53125f, sprite2.func_94209_e(), sprite2.func_94206_g(), color, sprite2));
        this.rays.addAll((Collection<? extends BakedQuad>)builder.build());
        final Random rand = new Random(425L + System.identityHashCode(stack));
        final Matrix4f matrix = new Matrix4f();
        matrix.setIdentity();
        final Vector4f b = new Vector4f();
        final Vector4f c = new Vector4f();
        final Vector4f d = new Vector4f();
        for (int i = 0; i < 16; ++i) {
            for (final Vector3f vec : this.vecs) {
                QuadHelper.rotate(6.2831855f * rand.nextFloat() + MCTimer.renderTimer / 360.0f, vec, matrix, matrix);
            }
            final float r = (1.0f + rand.nextFloat() * 0.5f) * progress / 255.0f;
            QuadHelper.rotate(MCTimer.renderTimer / 180.0f, new Vector3f(0.0f, 1.0f, 0.0f), matrix, matrix);
            b.set(0.0f, 0.126f * r, 0.5f * r, 1.0f);
            c.set(0.0f, -0.126f * r, 0.5f * r, 1.0f);
            d.set(0.0f, 0.0f, 0.6f * r, 1.0f);
            matrix.transform((Tuple4f)b);
            matrix.transform((Tuple4f)c);
            matrix.transform((Tuple4f)d);
            this.rays.add(QuadHelper.createBakedQuad(new UV[] { new UV(0.5f, 0.5f, 0.5f, 0.5f, 1.0f), new UV(0.5f + b.x, 0.5f + b.y, 0.5f + b.z, 1.0f, 0.0f), new UV(0.5f + d.x, 0.5f + d.y, 0.5f + d.z, 0.5f, 0.0f), new UV(0.5f + c.x, 0.5f + c.y, 0.5f + c.z, 0.0f, 0.0f) }, "gradient", false, -1));
            this.rays.add(QuadHelper.createBakedQuad(new UV[] { new UV(0.5f, 0.5f, 0.5f, 0.5f, 1.0f), new UV(0.5f + c.x, 0.5f + c.y, 0.5f + c.z, 0.0f, 0.0f), new UV(0.5f + d.x, 0.5f + d.y, 0.5f + d.z, 0.5f, 0.0f), new UV(0.5f + b.x, 0.5f + b.y, 0.5f + b.z, 1.0f, 0.0f) }, "gradient", false, -1));
        }
        model.addAllQuads(this.rays);
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        if (stack.func_77952_i() == stack.func_77958_k()) {
            return super.func_77667_c(stack) + ".empty";
        }
        return super.func_77667_c(stack);
    }
    
    static {
        ItemSunCrystal.creator = new IPlayerPowerCreator() {
            @Override
            public PlayerPower createPower(final EntityPlayer player, final ItemStack params) {
                return new PlayerLight(player);
            }
        };
    }
    
    public static class PlayerLight extends PlayerPower implements ILight
    {
        final double RADIUS = 5.0;
        Vec3d center;
        
        public PlayerLight(@Nonnull final EntityPlayer player) {
            super(player);
            this.loadPlayerCenter(player);
        }
        
        @Override
        public World getLightWorld() {
            return this.getPlayer().field_70170_p;
        }
        
        @Override
        public float getLightOffset(final BlockPos pos, final EnumSkyBlock type) {
            final double dx = pos.func_177958_n() - this.center.field_72450_a;
            final double dy = pos.func_177956_o() - this.center.field_72448_b;
            final double dz = pos.func_177952_p() - this.center.field_72449_c;
            final double t = 1.0 - Math.sqrt(dx * dx + dy * dy + dz * dz) / 5.0;
            return (float)MathHelper.func_76125_a((int)(t * 16.0), 0, 15);
        }
        
        @Override
        public EnumSkyBlock[] getLightType() {
            return new EnumSkyBlock[] { EnumSkyBlock.BLOCK };
        }
        
        @Override
        public float power(final EntityPlayer playerMP) {
            return 0.0f;
        }
        
        @Override
        public void powerChanged(final boolean powered) {
        }
        
        @Override
        public String getName() {
            return Lang.translate("FlashLight");
        }
        
        @Override
        public void tick() {
            final EntityPlayer player = this.getPlayer();
            this.loadPlayerCenter(player);
        }
        
        public void loadPlayerCenter(final EntityPlayer player) {
            this.center = new Vec3d(player.field_70165_t, player.field_70163_u, player.field_70161_v);
        }
        
        @Override
        public void tickClient() {
            final Vec3d pos = this.center;
            this.tick();
            if (this.center.func_72438_d(pos) > 0.01) {
                final World world = this.getPlayer().field_70170_p;
                world.func_147458_c((int)(this.center.field_72450_a - 5.0), (int)(this.center.field_72448_b - 5.0), (int)(this.center.field_72449_c - 5.0), (int)(this.center.field_72450_a + 5.0), (int)(this.center.field_72448_b + 5.0), (int)(this.center.field_72449_c + 5.0));
            }
            else {
                this.center = pos;
            }
        }
    }
}
