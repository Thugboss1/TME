// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.items;

import java.util.HashSet;
import com.zeitheron.thaumicadditions.init.ItemsTAR;
import javax.annotation.Nullable;
import net.minecraft.util.text.ITextComponent;
import com.zeitheron.thaumicadditions.ChatTA;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTBase;
import com.zeitheron.hammercore.utils.WorldUtil;
import net.minecraft.init.Items;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraft.entity.EntityList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import java.util.Iterator;
import com.zeitheron.thaumicadditions.config.ConfigsTAR;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.Vec3d;
import com.zeitheron.hammercore.utils.SoundUtil;
import net.minecraft.util.SoundCategory;
import thaumcraft.common.lib.SoundsTC;
import net.minecraft.entity.EntityLiving;
import com.zeitheron.hammercore.utils.base.Cast;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.storage.AnvilChunkLoader;
import java.util.UUID;
import net.minecraft.util.math.RayTraceResult;
import com.zeitheron.hammercore.net.HCNet;
import com.zeitheron.hammercore.raytracer.RayTracer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import java.util.Set;
import net.minecraft.item.Item;

public class ItemEntityCell extends Item
{
    public static final Set<Class<? extends Entity>> SAMPLE_BLACKLIST;
    
    public ItemEntityCell() {
        this.func_77655_b("dna_sample");
        this.func_77625_d(1);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final double reach = RayTracer.getBlockReachDistance(playerIn);
        final Vec3d vec3d = playerIn.func_174824_e(1.0f);
        final Vec3d vec3d2 = playerIn.func_70676_i(1.0f);
        final Vec3d vec3d3 = vec3d.func_72441_c(vec3d2.field_72450_a * reach, vec3d2.field_72448_b * reach, vec3d2.field_72449_c * reach);
        final RayTraceResult r = worldIn.func_147447_a(vec3d, vec3d3, false, false, true);
        final ItemStack stack = playerIn.func_184586_b(handIn);
        if (!worldIn.field_72995_K && playerIn.func_70093_af()) {
            if (stack.func_77942_o() && stack.func_77978_p().func_150297_b("Entity", 10)) {
                stack.func_77978_p().func_82580_o("Entity");
                HCNet.swingArm(playerIn, handIn);
            }
        }
        else if (!worldIn.field_72995_K && r != null && r.field_72313_a == RayTraceResult.Type.BLOCK && stack.func_77942_o() && stack.func_77978_p().func_150297_b("Entity", 10)) {
            final NBTTagCompound nbttagcompound = stack.func_77978_p().func_74775_l("Entity").func_74775_l("Data");
            final BlockPos pos = r.func_178782_a().func_177972_a(r.field_178784_b);
            final World world = worldIn;
            nbttagcompound.func_74778_a("id", stack.func_77978_p().func_74775_l("Entity").func_74779_i("Id"));
            final UUID uuid = UUID.randomUUID();
            nbttagcompound.func_74778_a("UUID", uuid.toString());
            final NBTTagList nbttaglist = nbttagcompound.func_150295_c("Pos", 6);
            final double d0 = pos.func_177958_n() + 0.5;
            final double d2 = pos.func_177956_o() + 0.5;
            final double d3 = pos.func_177952_p() + 0.5;
            final Entity entity = AnvilChunkLoader.func_186054_a(nbttagcompound, world, d0, d2, d3, false);
            if (entity != null) {
                entity.func_184221_a(uuid);
                final WorldServer ws = (WorldServer)Cast.cast((Object)world, (Class)WorldServer.class);
                for (int k = 0; k < 16 && ws != null && ws.func_175733_a(entity.func_110124_au()) != null; ++k) {
                    entity.func_184221_a(UUID.randomUUID());
                }
                final EntityLiving entityliving = (entity instanceof EntityLiving) ? entity : null;
                entity.func_70012_b(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, world.field_73012_v.nextFloat() * 360.0f, 0.0f);
                AnvilChunkLoader.func_186052_a(entity, world);
                SoundUtil.playSoundEffect(world, SoundsTC.poof.getRegistryName().toString(), pos, 1.0f, 1.0f, SoundCategory.PLAYERS);
                stack.func_77978_p().func_82580_o("Entity");
                HCNet.swingArm(playerIn, handIn);
            }
        }
        return (ActionResult<ItemStack>)super.func_77659_a(worldIn, playerIn, handIn);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            items.add((Object)new ItemStack((Item)this));
            for (final EntityEntry e : GameRegistry.findRegistry((Class)EntityEntry.class).getValuesCollection()) {
                if (e.getEgg() != null && !ConfigsTAR.entityBlacklist.contains(e.getRegistryName())) {
                    items.add((Object)sample(e, null));
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack sample, final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (sample.func_190926_b() || !sample.func_77942_o() || !sample.func_77978_p().func_150297_b("Entity", 10)) {
            tooltip.add(I18n.func_135052_a("item.thaumadditions:dna_sample.blank", new Object[0]));
            return;
        }
        final NBTTagCompound nbt = sample.func_77978_p().func_74775_l("Entity");
        final EntityEntry entry = (EntityEntry)GameRegistry.findRegistry((Class)EntityEntry.class).getValue(new ResourceLocation(nbt.func_74779_i("Id")));
        if (entry != null) {
            tooltip.add(I18n.func_135052_a("item.thaumadditions:dna_sample.entity", new Object[0]) + ": " + I18n.func_135052_a("entity." + entry.getName() + ".name", new Object[0]));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public int getColor(final ItemStack sample, final int layer) {
        if (layer != 1 && layer != 2) {
            return 16777215;
        }
        if (sample.func_190926_b() || !sample.func_77942_o() || !sample.func_77978_p().func_150297_b("Entity", 10)) {
            return 16777215;
        }
        final NBTTagCompound nbt = sample.func_77978_p().func_74775_l("Entity");
        final EntityEntry entry = (EntityEntry)GameRegistry.findRegistry((Class)EntityEntry.class).getValue(new ResourceLocation(nbt.func_74779_i("Id")));
        if (entry != null && entry.getEgg() != null) {
            final EntityList.EntityEggInfo inf = entry.getEgg();
            return (layer == 2) ? inf.field_75611_b : inf.field_75612_c;
        }
        return 16777215;
    }
    
    public boolean onLeftClickEntity(final ItemStack stack, final EntityPlayer player, final Entity entity) {
        NBTTagCompound nbt = stack.func_77978_p();
        if (nbt == null) {
            stack.func_77982_d(nbt = new NBTTagCompound());
        }
        final EntityEntry ee = EntityRegistry.getEntry((Class)entity.getClass());
        if (!nbt.func_74764_b("Entity") && !player.field_70170_p.field_72995_K && ee != null && !ConfigsTAR.entityBlacklist.contains(ee.getRegistryName())) {
            final NBTTagCompound sampled = sampleNBT(null, entity);
            if (sampled != null && !sampled.func_82582_d()) {
                final NBTTagCompound data = sampled.func_74775_l("Data");
                if (data.func_74767_n("Leashed")) {
                    data.func_74757_a("Leashed", false);
                    data.func_82580_o("Leash");
                    WorldUtil.spawnItemStack(player.field_70170_p, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, new ItemStack(Items.field_151058_ca));
                }
                nbt.func_74782_a("Entity", (NBTBase)sampled);
                SoundUtil.playSoundEffect(player.field_70170_p, SoundsTC.poof.getRegistryName().toString(), player.func_180425_c(), 1.0f, 1.0f, SoundCategory.PLAYERS);
                entity.func_70106_y();
                return true;
            }
            final TextComponentTranslation tct = new TextComponentTranslation("status.thaumadditions:dna_unpickable" + ((entity instanceof EntityLivingBase) ? "" : ".1"), new Object[0]);
            tct.func_150256_b().func_150238_a(TextFormatting.DARK_RED);
            ChatTA.sendMessage(player, (ITextComponent)tct);
            SoundUtil.playSoundEffect(player.field_70170_p, SoundsTC.wandfail.getRegistryName().toString(), player.func_180425_c(), 1.0f, 1.0f, SoundCategory.PLAYERS);
        }
        return false;
    }
    
    public static ItemStack sample(@Nullable final EntityEntry entry, @Nullable final Entity entity) {
        final ItemStack stack = new ItemStack((Item)ItemsTAR.ENTITY_CELL);
        final NBTTagCompound sampled = sampleNBT(entry, entity);
        if (sampled == null) {
            return stack;
        }
        final NBTTagCompound nbt = new NBTTagCompound();
        stack.func_77982_d(nbt);
        nbt.func_74782_a("Entity", (NBTBase)sampled);
        return stack;
    }
    
    @Nullable
    public static NBTTagCompound sampleNBT(@Nullable EntityEntry entry, @Nullable final Entity entity) {
        if (entry == null && entity != null) {
            entry = EntityRegistry.getEntry((Class)entity.getClass());
        }
        if (entry == null) {
            return null;
        }
        if (ItemEntityCell.SAMPLE_BLACKLIST.contains(entry.getEntityClass())) {
            return null;
        }
        final NBTTagCompound nbt = new NBTTagCompound();
        nbt.func_74778_a("Id", entry.getRegistryName().toString());
        if (entity != null) {
            nbt.func_74782_a("Data", (NBTBase)entity.serializeNBT());
        }
        return (entry.getEgg() == null) ? null : nbt;
    }
    
    @Nullable
    public static Entity createFromDNA(final ItemStack sample, final World world, final Vec3d pos, final boolean spawn) {
        if (sample.func_190926_b() || !sample.func_77942_o() || !sample.func_77978_p().func_150297_b("Entity", 10)) {
            return null;
        }
        final NBTTagCompound nbt = sample.func_77978_p().func_74775_l("Entity");
        final EntityEntry entry = (EntityEntry)GameRegistry.findRegistry((Class)EntityEntry.class).getValue(new ResourceLocation(nbt.func_74779_i("Id")));
        if (entry != null) {
            final Entity ent = entry.newInstance(world);
            if (ent != null) {
                if (nbt.func_150297_b("Data", 10)) {
                    ent.deserializeNBT(nbt.func_74775_l("Data"));
                }
                final Entity entity = ent;
                final Entity entity2 = ent;
                final double field_72450_a = pos.field_72450_a;
                entity2.field_70169_q = field_72450_a;
                entity.field_70165_t = field_72450_a;
                final Entity entity3 = ent;
                final Entity entity4 = ent;
                final double field_72448_b = pos.field_72448_b;
                entity4.field_70167_r = field_72448_b;
                entity3.field_70163_u = field_72448_b;
                final Entity entity5 = ent;
                final Entity entity6 = ent;
                final double field_72449_c = pos.field_72449_c;
                entity6.field_70166_s = field_72449_c;
                entity5.field_70161_v = field_72449_c;
                ent.func_70634_a(pos.field_72450_a, pos.field_72448_b, pos.field_72449_c);
                if (spawn && !world.field_72995_K) {
                    world.func_72838_d(ent);
                }
                return ent;
            }
        }
        return null;
    }
    
    static {
        SAMPLE_BLACKLIST = new HashSet<Class<? extends Entity>>();
    }
}
