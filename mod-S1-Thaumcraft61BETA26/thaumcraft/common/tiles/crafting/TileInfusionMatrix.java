// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.tiles.crafting;

import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import thaumcraft.client.fx.FXDispatcher;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import java.util.Set;
import thaumcraft.api.crafting.IInfusionStabiliserExt;
import thaumcraft.api.crafting.IInfusionStabiliser;
import net.minecraft.init.Blocks;
import java.util.HashSet;
import java.util.Map;
import net.minecraft.inventory.IInventory;
import thaumcraft.common.container.InventoryFake;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantment;
import thaumcraft.api.aura.AuraHelper;
import thaumcraft.api.blocks.BlocksTC;
import thaumcraft.common.lib.utils.InventoryUtils;
import net.minecraft.util.math.MathHelper;
import thaumcraft.common.tiles.devices.TileStabilizer;
import thaumcraft.api.capabilities.IPlayerWarp;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.capabilities.IPlayerKnowledge;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.entity.player.EntityPlayerMP;
import thaumcraft.api.capabilities.ThaumcraftCapabilities;
import thaumcraft.api.potions.PotionVisExhaust;
import net.minecraft.potion.PotionEffect;
import thaumcraft.api.potions.PotionFluxTaint;
import thaumcraft.common.lib.network.fx.PacketFXBlockArc;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import thaumcraft.common.lib.events.EssentiaHandler;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import thaumcraft.common.lib.network.fx.PacketFXInfusionSource;
import thaumcraft.common.lib.network.PacketHandler;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.Entity;
import thaumcraft.api.ThaumcraftInvHelper;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.crafting.InfusionRecipe;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.SoundCategory;
import thaumcraft.common.lib.SoundsTC;
import java.util.List;
import thaumcraft.common.lib.crafting.ThaumcraftCraftingManager;
import net.minecraft.entity.player.EntityPlayer;
import thaumcraft.common.blocks.basic.BlockPillar;
import thaumcraft.common.blocks.devices.BlockPedestal;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import java.text.DecimalFormat;
import net.minecraft.block.Block;
import java.util.HashMap;
import net.minecraft.item.ItemStack;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.util.math.BlockPos;
import java.util.ArrayList;
import thaumcraft.api.items.IGogglesDisplayExtended;
import net.minecraft.util.ITickable;
import thaumcraft.api.aspects.IAspectContainer;
import thaumcraft.api.casters.IInteractWithCaster;
import thaumcraft.common.tiles.TileThaumcraft;

public class TileInfusionMatrix extends TileThaumcraft implements IInteractWithCaster, IAspectContainer, ITickable, IGogglesDisplayExtended
{
    private ArrayList<BlockPos> pedestals;
    private int dangerCount;
    public boolean active;
    public boolean crafting;
    public boolean checkSurroundings;
    public float costMult;
    private int cycleTime;
    public int stabilityCap;
    public float stability;
    public float stabilityReplenish;
    private AspectList recipeEssentia;
    private ArrayList<ItemStack> recipeIngredients;
    private Object recipeOutput;
    private String recipePlayer;
    private String recipeOutputLabel;
    private ItemStack recipeInput;
    private int recipeInstability;
    private int recipeXP;
    private int recipeType;
    public HashMap<String, SourceFX> sourceFX;
    public int count;
    public int craftCount;
    public float startUp;
    private int countDelay;
    ArrayList<ItemStack> ingredients;
    int itemCount;
    private ArrayList<BlockPos> problemBlocks;
    HashMap<Block, Integer> tempBlockCount;
    static DecimalFormat myFormatter;
    
    public TileInfusionMatrix() {
        this.pedestals = new ArrayList<BlockPos>();
        this.dangerCount = 0;
        this.active = false;
        this.crafting = false;
        this.checkSurroundings = true;
        this.costMult = 0.0f;
        this.cycleTime = 20;
        this.stabilityCap = 25;
        this.stability = 0.0f;
        this.stabilityReplenish = 0.0f;
        this.recipeEssentia = new AspectList();
        this.recipeIngredients = null;
        this.recipeOutput = null;
        this.recipePlayer = null;
        this.recipeOutputLabel = null;
        this.recipeInput = null;
        this.recipeInstability = 0;
        this.recipeXP = 0;
        this.recipeType = 0;
        this.sourceFX = new HashMap<String, SourceFX>();
        this.count = 0;
        this.craftCount = 0;
        this.countDelay = this.cycleTime / 2;
        this.ingredients = new ArrayList<ItemStack>();
        this.itemCount = 0;
        this.problemBlocks = new ArrayList<BlockPos>();
        this.tempBlockCount = new HashMap<Block, Integer>();
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        return new AxisAlignedBB(this.func_174877_v().func_177958_n() - 0.1, this.func_174877_v().func_177956_o() - 0.1, this.func_174877_v().func_177952_p() - 0.1, this.func_174877_v().func_177958_n() + 1.1, this.func_174877_v().func_177956_o() + 1.1, this.func_174877_v().func_177952_p() + 1.1);
    }
    
    @Override
    public void readSyncNBT(final NBTTagCompound nbtCompound) {
        this.active = nbtCompound.func_74767_n("active");
        this.crafting = nbtCompound.func_74767_n("crafting");
        this.stability = nbtCompound.func_74760_g("stability");
        this.recipeInstability = nbtCompound.func_74762_e("recipeinst");
        this.recipeEssentia.readFromNBT(nbtCompound);
    }
    
    @Override
    public NBTTagCompound writeSyncNBT(final NBTTagCompound nbtCompound) {
        nbtCompound.func_74757_a("active", this.active);
        nbtCompound.func_74757_a("crafting", this.crafting);
        nbtCompound.func_74776_a("stability", this.stability);
        nbtCompound.func_74768_a("recipeinst", this.recipeInstability);
        this.recipeEssentia.writeToNBT(nbtCompound);
        return nbtCompound;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtCompound) {
        super.func_145839_a(nbtCompound);
        final NBTTagList nbttaglist = nbtCompound.func_150295_c("recipein", 10);
        this.recipeIngredients = new ArrayList<ItemStack>();
        for (int i = 0; i < nbttaglist.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound1 = nbttaglist.func_150305_b(i);
            this.recipeIngredients.add(new ItemStack(nbttagcompound1));
        }
        final String rot = nbtCompound.func_74779_i("rotype");
        if (rot != null && rot.equals("@")) {
            this.recipeOutput = new ItemStack(nbtCompound.func_74775_l("recipeout"));
        }
        else if (rot != null) {
            this.recipeOutputLabel = rot;
            this.recipeOutput = nbtCompound.func_74781_a("recipeout");
        }
        this.recipeInput = new ItemStack(nbtCompound.func_74775_l("recipeinput"));
        this.recipeType = nbtCompound.func_74762_e("recipetype");
        this.recipeXP = nbtCompound.func_74762_e("recipexp");
        this.recipePlayer = nbtCompound.func_74779_i("recipeplayer");
        if (this.recipePlayer.isEmpty()) {
            this.recipePlayer = null;
        }
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtCompound) {
        super.func_189515_b(nbtCompound);
        if (this.recipeIngredients != null && this.recipeIngredients.size() > 0) {
            final NBTTagList nbttaglist = new NBTTagList();
            for (final ItemStack stack : this.recipeIngredients) {
                if (!stack.func_190926_b()) {
                    final NBTTagCompound nbttagcompound1 = new NBTTagCompound();
                    nbttagcompound1.func_74774_a("item", (byte)this.count);
                    stack.func_77955_b(nbttagcompound1);
                    nbttaglist.func_74742_a((NBTBase)nbttagcompound1);
                    ++this.count;
                }
            }
            nbtCompound.func_74782_a("recipein", (NBTBase)nbttaglist);
        }
        if (this.recipeOutput != null && this.recipeOutput instanceof ItemStack) {
            nbtCompound.func_74778_a("rotype", "@");
        }
        if (this.recipeOutput != null && this.recipeOutput instanceof NBTBase) {
            nbtCompound.func_74778_a("rotype", this.recipeOutputLabel);
        }
        if (this.recipeOutput != null && this.recipeOutput instanceof ItemStack) {
            nbtCompound.func_74782_a("recipeout", (NBTBase)((ItemStack)this.recipeOutput).func_77955_b(new NBTTagCompound()));
        }
        if (this.recipeOutput != null && this.recipeOutput instanceof NBTBase) {
            nbtCompound.func_74782_a("recipeout", (NBTBase)this.recipeOutput);
        }
        if (this.recipeInput != null) {
            nbtCompound.func_74782_a("recipeinput", (NBTBase)this.recipeInput.func_77955_b(new NBTTagCompound()));
        }
        nbtCompound.func_74768_a("recipetype", this.recipeType);
        nbtCompound.func_74768_a("recipexp", this.recipeXP);
        if (this.recipePlayer == null) {
            nbtCompound.func_74778_a("recipeplayer", "");
        }
        else {
            nbtCompound.func_74778_a("recipeplayer", this.recipePlayer);
        }
        return nbtCompound;
    }
    
    private EnumStability getStability() {
        return (this.stability > this.stabilityCap / 2) ? EnumStability.VERY_STABLE : ((this.stability >= 0.0f) ? EnumStability.STABLE : ((this.stability > -25.0f) ? EnumStability.UNSTABLE : EnumStability.VERY_UNSTABLE));
    }
    
    private float getModFromCurrentStability() {
        switch (this.getStability()) {
            case VERY_STABLE: {
                return 5.0f;
            }
            case STABLE: {
                return 6.0f;
            }
            case UNSTABLE: {
                return 7.0f;
            }
            case VERY_UNSTABLE: {
                return 8.0f;
            }
            default: {
                return 1.0f;
            }
        }
    }
    
    public void func_73660_a() {
        ++this.count;
        if (this.checkSurroundings) {
            this.checkSurroundings = false;
            this.getSurroundings();
        }
        if (this.field_145850_b.field_72995_K) {
            this.doEffects();
        }
        else {
            if (this.count % (this.crafting ? 20 : 100) == 0 && !this.validLocation()) {
                this.active = false;
                this.func_70296_d();
                this.syncTile(false);
                return;
            }
            if (this.active && !this.crafting && this.stability < this.stabilityCap && this.count % Math.max(5, this.countDelay) == 0) {
                this.stability += Math.max(0.1f, this.stabilityReplenish);
                if (this.stability > this.stabilityCap) {
                    this.stability = (float)this.stabilityCap;
                }
                this.func_70296_d();
                this.syncTile(false);
            }
            if (this.active && this.crafting && this.count % this.countDelay == 0) {
                this.craftCycle();
                this.func_70296_d();
            }
        }
    }
    
    public boolean validLocation() {
        return this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(0, -2, 0)).func_177230_c() instanceof BlockPedestal && this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(1, -2, 1)).func_177230_c() instanceof BlockPillar && this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(-1, -2, 1)).func_177230_c() instanceof BlockPillar && this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(1, -2, -1)).func_177230_c() instanceof BlockPillar && this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(-1, -2, -1)).func_177230_c() instanceof BlockPillar;
    }
    
    public void craftingStart(final EntityPlayer player) {
        if (!this.validLocation()) {
            this.active = false;
            this.func_70296_d();
            this.syncTile(false);
            return;
        }
        this.getSurroundings();
        TileEntity te = null;
        this.recipeInput = ItemStack.field_190927_a;
        te = this.field_145850_b.func_175625_s(this.field_174879_c.func_177979_c(2));
        if (te != null && te instanceof TilePedestal) {
            final TilePedestal ped = (TilePedestal)te;
            if (!ped.func_70301_a(0).func_190926_b()) {
                this.recipeInput = ped.func_70301_a(0).func_77946_l();
            }
        }
        if (this.recipeInput == null || this.recipeInput.func_190926_b()) {
            return;
        }
        final ArrayList<ItemStack> components = new ArrayList<ItemStack>();
        for (final BlockPos cc : this.pedestals) {
            te = this.field_145850_b.func_175625_s(cc);
            if (te != null && te instanceof TilePedestal) {
                final TilePedestal ped2 = (TilePedestal)te;
                if (ped2.func_70301_a(0).func_190926_b()) {
                    continue;
                }
                components.add(ped2.func_70301_a(0).func_77946_l());
            }
        }
        if (components.size() == 0) {
            return;
        }
        final InfusionRecipe recipe = ThaumcraftCraftingManager.findMatchingInfusionRecipe(components, this.recipeInput, player);
        if (this.costMult < 0.5) {
            this.costMult = 0.5f;
        }
        if (recipe != null) {
            this.recipeType = 0;
            this.recipeIngredients = components;
            if (recipe.getRecipeOutput(player, this.recipeInput, components) instanceof Object[]) {
                final Object[] obj = (Object[])recipe.getRecipeOutput(player, this.recipeInput, components);
                this.recipeOutputLabel = (String)obj[0];
                this.recipeOutput = obj[1];
            }
            else {
                this.recipeOutput = recipe.getRecipeOutput(player, this.recipeInput, components);
            }
            this.recipeInstability = recipe.getInstability(player, this.recipeInput, components);
            final AspectList al = recipe.getAspects(player, this.recipeInput, components);
            final AspectList al2 = new AspectList();
            for (final Aspect as : al.getAspects()) {
                if ((int)(al.getAmount(as) * this.costMult) > 0) {
                    al2.add(as, (int)(al.getAmount(as) * this.costMult));
                }
            }
            this.recipeEssentia = al2;
            this.recipePlayer = player.func_70005_c_();
            this.crafting = true;
            this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, SoundsTC.craftstart, SoundCategory.BLOCKS, 0.5f, 1.0f);
            this.syncTile(false);
            this.func_70296_d();
        }
    }
    
    private float getLossPerCycle() {
        return this.recipeInstability / this.getModFromCurrentStability();
    }
    
    public void craftCycle() {
        boolean valid = false;
        final float ff = this.field_145850_b.field_73012_v.nextFloat() * this.getLossPerCycle();
        this.stability -= ff;
        this.stability += this.stabilityReplenish;
        if (this.stability < -100.0f) {
            this.stability = -100.0f;
        }
        if (this.stability > this.stabilityCap) {
            this.stability = (float)this.stabilityCap;
        }
        TileEntity te = this.field_145850_b.func_175625_s(this.field_174879_c.func_177979_c(2));
        if (te != null && te instanceof TilePedestal) {
            final TilePedestal ped = (TilePedestal)te;
            if (!ped.func_70301_a(0).func_190926_b()) {
                final ItemStack i2 = ped.func_70301_a(0).func_77946_l();
                if (this.recipeInput.func_77952_i() == 32767) {
                    i2.func_77964_b(32767);
                }
                if (ThaumcraftInvHelper.areItemStacksEqualForCrafting(i2, this.recipeInput)) {
                    valid = true;
                }
            }
        }
        if (!valid || (this.stability < 0.0f && this.field_145850_b.field_73012_v.nextInt(1500) <= Math.abs(this.stability))) {
            switch (this.field_145850_b.field_73012_v.nextInt(24)) {
                case 0:
                case 1:
                case 2:
                case 3: {
                    this.inEvEjectItem(0);
                    break;
                }
                case 4:
                case 5:
                case 6: {
                    this.inEvWarp();
                    break;
                }
                case 7:
                case 8:
                case 9: {
                    this.inEvZap(false);
                    break;
                }
                case 10:
                case 11: {
                    this.inEvZap(true);
                    break;
                }
                case 12:
                case 13: {
                    this.inEvEjectItem(1);
                    break;
                }
                case 14:
                case 15: {
                    this.inEvEjectItem(2);
                    break;
                }
                case 16: {
                    this.inEvEjectItem(3);
                    break;
                }
                case 17: {
                    this.inEvEjectItem(4);
                    break;
                }
                case 18:
                case 19: {
                    this.inEvHarm(false);
                    break;
                }
                case 20:
                case 21: {
                    this.inEvEjectItem(5);
                    break;
                }
                case 22: {
                    this.inEvHarm(true);
                    break;
                }
                case 23: {
                    this.field_145850_b.func_72876_a((Entity)null, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5, 1.5f + this.field_145850_b.field_73012_v.nextFloat(), false);
                    break;
                }
            }
            this.stability += 5.0f + this.field_145850_b.field_73012_v.nextFloat() * 5.0f;
            this.inResAdd();
            if (valid) {
                return;
            }
        }
        if (!valid) {
            this.crafting = false;
            this.recipeEssentia = new AspectList();
            this.recipeInstability = 0;
            this.syncTile(false);
            this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, SoundsTC.craftfail, SoundCategory.BLOCKS, 1.0f, 0.6f);
            this.func_70296_d();
            return;
        }
        if (this.recipeType == 1 && this.recipeXP > 0) {
            final List<EntityPlayer> targets = this.field_145850_b.func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p(), (double)(this.func_174877_v().func_177958_n() + 1), (double)(this.func_174877_v().func_177956_o() + 1), (double)(this.func_174877_v().func_177952_p() + 1)).func_72314_b(10.0, 10.0, 10.0));
            if (targets != null && targets.size() > 0) {
                for (final EntityPlayer target : targets) {
                    if (target.field_71075_bZ.field_75098_d || target.field_71068_ca > 0) {
                        if (!target.field_71075_bZ.field_75098_d) {
                            target.func_82242_a(-1);
                        }
                        --this.recipeXP;
                        target.func_70097_a(DamageSource.field_76376_m, (float)this.field_145850_b.field_73012_v.nextInt(2));
                        PacketHandler.INSTANCE.sendToAllAround((IMessage)new PacketFXInfusionSource(this.field_174879_c, this.field_174879_c, target.func_145782_y()), new NetworkRegistry.TargetPoint(this.func_145831_w().field_73011_w.getDimension(), (double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), 32.0));
                        target.func_184185_a(SoundEvents.field_187659_cY, 1.0f, 2.0f + this.field_145850_b.field_73012_v.nextFloat() * 0.4f);
                        this.countDelay = this.cycleTime;
                        return;
                    }
                }
                final Aspect[] ingEss = this.recipeEssentia.getAspects();
                if (ingEss != null && ingEss.length > 0 && this.field_145850_b.field_73012_v.nextInt(3) == 0) {
                    final Aspect as = ingEss[this.field_145850_b.field_73012_v.nextInt(ingEss.length)];
                    this.recipeEssentia.add(as, 1);
                    this.stability -= 0.25f;
                    this.syncTile(false);
                    this.func_70296_d();
                }
            }
            return;
        }
        if (this.recipeType == 1 && this.recipeXP == 0) {
            this.countDelay = this.cycleTime / 2;
        }
        if (this.countDelay < 1) {
            this.countDelay = 1;
        }
        if (this.recipeEssentia.visSize() > 0) {
            for (final Aspect aspect : this.recipeEssentia.getAspects()) {
                final int na = this.recipeEssentia.getAmount(aspect);
                if (na > 0) {
                    if (EssentiaHandler.drainEssentia(this, aspect, null, 12, (na > 1) ? this.countDelay : 0)) {
                        this.recipeEssentia.reduce(aspect, 1);
                        this.syncTile(false);
                        this.func_70296_d();
                        return;
                    }
                    this.stability -= 0.25f;
                    this.syncTile(false);
                    this.func_70296_d();
                }
            }
            this.checkSurroundings = true;
            return;
        }
        if (this.recipeIngredients.size() > 0) {
            for (int a = 0; a < this.recipeIngredients.size(); ++a) {
                for (final BlockPos cc : this.pedestals) {
                    te = this.field_145850_b.func_175625_s(cc);
                    if (te != null && te instanceof TilePedestal && ((TilePedestal)te).func_70301_a(0) != null && !((TilePedestal)te).func_70301_a(0).func_190926_b() && ThaumcraftInvHelper.areItemStacksEqualForCrafting(((TilePedestal)te).func_70301_a(0), this.recipeIngredients.get(a))) {
                        if (this.itemCount == 0) {
                            this.itemCount = 5;
                            PacketHandler.INSTANCE.sendToAllAround((IMessage)new PacketFXInfusionSource(this.field_174879_c, cc, 0), new NetworkRegistry.TargetPoint(this.func_145831_w().field_73011_w.getDimension(), (double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), 32.0));
                        }
                        else if (this.itemCount-- <= 1) {
                            final ItemStack is = ((TilePedestal)te).func_70301_a(0).func_77973_b().getContainerItem(((TilePedestal)te).func_70301_a(0));
                            ((TilePedestal)te).func_70299_a(0, (is == null || is.func_190926_b()) ? ItemStack.field_190927_a : is.func_77946_l());
                            ((TilePedestal)te).func_70296_d();
                            ((TilePedestal)te).syncTile(false);
                            this.recipeIngredients.remove(a);
                            this.func_70296_d();
                        }
                        return;
                    }
                }
                final Aspect[] ingEss = this.recipeEssentia.getAspects();
                if (ingEss != null && ingEss.length > 0 && this.field_145850_b.field_73012_v.nextInt(1 + a) == 0) {
                    final Aspect as = ingEss[this.field_145850_b.field_73012_v.nextInt(ingEss.length)];
                    this.recipeEssentia.add(as, 1);
                    this.stability -= 0.25f;
                    this.syncTile(false);
                    this.func_70296_d();
                }
            }
            return;
        }
        this.crafting = false;
        this.craftingFinish(this.recipeOutput, this.recipeOutputLabel);
        this.recipeOutput = null;
        this.syncTile(false);
        this.func_70296_d();
    }
    
    private void inEvZap(final boolean all) {
        final List<EntityLivingBase> targets = this.field_145850_b.func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p(), (double)(this.func_174877_v().func_177958_n() + 1), (double)(this.func_174877_v().func_177956_o() + 1), (double)(this.func_174877_v().func_177952_p() + 1)).func_72314_b(10.0, 10.0, 10.0));
        if (targets != null && targets.size() > 0) {
            for (final EntityLivingBase target : targets) {
                PacketHandler.INSTANCE.sendToAllAround((IMessage)new PacketFXBlockArc(this.field_174879_c, (Entity)target, 0.3f - this.field_145850_b.field_73012_v.nextFloat() * 0.1f, 0.0f, 0.3f - this.field_145850_b.field_73012_v.nextFloat() * 0.1f), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.getDimension(), (double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), 32.0));
                target.func_70097_a(DamageSource.field_76376_m, (float)(4 + this.field_145850_b.field_73012_v.nextInt(4)));
                if (!all) {
                    break;
                }
            }
        }
    }
    
    private void inEvHarm(final boolean all) {
        final List<EntityLivingBase> targets = this.field_145850_b.func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p(), (double)(this.func_174877_v().func_177958_n() + 1), (double)(this.func_174877_v().func_177956_o() + 1), (double)(this.func_174877_v().func_177952_p() + 1)).func_72314_b(10.0, 10.0, 10.0));
        if (targets != null && targets.size() > 0) {
            for (final EntityLivingBase target : targets) {
                if (this.field_145850_b.field_73012_v.nextBoolean()) {
                    target.func_70690_d(new PotionEffect(PotionFluxTaint.instance, 120, 0, false, true));
                }
                else {
                    final PotionEffect pe = new PotionEffect(PotionVisExhaust.instance, 2400, 0, true, true);
                    pe.getCurativeItems().clear();
                    target.func_70690_d(pe);
                }
                if (!all) {
                    break;
                }
            }
        }
    }
    
    private void inResAdd() {
        final List<EntityPlayer> targets = this.field_145850_b.func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p(), (double)(this.func_174877_v().func_177958_n() + 1), (double)(this.func_174877_v().func_177956_o() + 1), (double)(this.func_174877_v().func_177952_p() + 1)).func_186662_g(10.0));
        if (targets != null && targets.size() > 0) {
            for (final EntityPlayer player : targets) {
                final IPlayerKnowledge knowledge = ThaumcraftCapabilities.getKnowledge(player);
                if (!knowledge.isResearchKnown("!INSTABILITY")) {
                    knowledge.addResearch("!INSTABILITY");
                    knowledge.sync((EntityPlayerMP)player);
                    player.func_146105_b((ITextComponent)new TextComponentString(TextFormatting.DARK_PURPLE + I18n.func_74838_a("got.instability")), true);
                }
            }
        }
    }
    
    private void inEvWarp() {
        final List<EntityPlayer> targets = this.field_145850_b.func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p(), (double)(this.func_174877_v().func_177958_n() + 1), (double)(this.func_174877_v().func_177956_o() + 1), (double)(this.func_174877_v().func_177952_p() + 1)).func_186662_g(10.0));
        if (targets != null && targets.size() > 0) {
            final EntityPlayer target = targets.get(this.field_145850_b.field_73012_v.nextInt(targets.size()));
            if (this.field_145850_b.field_73012_v.nextFloat() < 0.25f) {
                ThaumcraftApi.internalMethods.addWarpToPlayer(target, 1, IPlayerWarp.EnumWarpType.NORMAL);
            }
            else {
                ThaumcraftApi.internalMethods.addWarpToPlayer(target, 2 + this.field_145850_b.field_73012_v.nextInt(4), IPlayerWarp.EnumWarpType.TEMPORARY);
            }
        }
    }
    
    private void inEvEjectItem(final int type) {
        for (int retries = 0; retries < 25 && this.pedestals.size() > 0; ++retries) {
            final BlockPos cc = this.pedestals.get(this.field_145850_b.field_73012_v.nextInt(this.pedestals.size()));
            final TileEntity te = this.field_145850_b.func_175625_s(cc);
            if (te != null && te instanceof TilePedestal && ((TilePedestal)te).func_70301_a(0) != null && !((TilePedestal)te).func_70301_a(0).func_190926_b()) {
                final BlockPos stabPos = ((TilePedestal)te).findInstabilityMitigator();
                if (stabPos != null) {
                    final TileEntity ste = this.field_145850_b.func_175625_s(stabPos);
                    if (ste != null && ste instanceof TileStabilizer) {
                        final TileStabilizer tste = (TileStabilizer)ste;
                        if (tste.mitigate(MathHelper.func_76136_a(this.field_145850_b.field_73012_v, 5, 10))) {
                            this.field_145850_b.func_175641_c(cc, this.field_145850_b.func_180495_p(cc).func_177230_c(), 5, 0);
                            PacketHandler.INSTANCE.sendToAllAround((IMessage)new PacketFXBlockArc(this.field_174879_c, cc.func_177984_a(), 0.3f - this.field_145850_b.field_73012_v.nextFloat() * 0.1f, 0.0f, 0.3f - this.field_145850_b.field_73012_v.nextFloat() * 0.1f), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.getDimension(), (double)cc.func_177958_n(), (double)cc.func_177956_o(), (double)cc.func_177952_p(), 32.0));
                            PacketHandler.INSTANCE.sendToAllAround((IMessage)new PacketFXBlockArc(cc.func_177984_a(), stabPos, 0.3f - this.field_145850_b.field_73012_v.nextFloat() * 0.1f, 0.0f, 0.3f - this.field_145850_b.field_73012_v.nextFloat() * 0.1f), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.getDimension(), (double)stabPos.func_177958_n(), (double)stabPos.func_177956_o(), (double)stabPos.func_177952_p(), 32.0));
                            return;
                        }
                    }
                }
                if (type <= 3 || type == 5) {
                    InventoryUtils.dropItems(this.field_145850_b, cc);
                }
                else {
                    ((TilePedestal)te).func_70299_a(0, ItemStack.field_190927_a);
                }
                ((TilePedestal)te).func_70296_d();
                ((TilePedestal)te).syncTile(false);
                if (type == 1 || type == 3) {
                    this.field_145850_b.func_175656_a(cc.func_177984_a(), BlocksTC.fluxGoo.func_176223_P());
                    this.field_145850_b.func_184133_a((EntityPlayer)null, cc, SoundEvents.field_187615_H, SoundCategory.BLOCKS, 0.3f, 1.0f);
                }
                else if (type == 2 || type == 4) {
                    final int a = 5 + this.field_145850_b.field_73012_v.nextInt(5);
                    AuraHelper.polluteAura(this.field_145850_b, cc, (float)a, true);
                }
                else if (type == 5) {
                    this.field_145850_b.func_72876_a((Entity)null, (double)(cc.func_177958_n() + 0.5f), (double)(cc.func_177956_o() + 0.5f), (double)(cc.func_177952_p() + 0.5f), 1.0f, false);
                }
                this.field_145850_b.func_175641_c(cc, this.field_145850_b.func_180495_p(cc).func_177230_c(), 11, 0);
                PacketHandler.INSTANCE.sendToAllAround((IMessage)new PacketFXBlockArc(this.field_174879_c, cc.func_177984_a(), 0.3f - this.field_145850_b.field_73012_v.nextFloat() * 0.1f, 0.0f, 0.3f - this.field_145850_b.field_73012_v.nextFloat() * 0.1f), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.getDimension(), (double)cc.func_177958_n(), (double)cc.func_177956_o(), (double)cc.func_177952_p(), 32.0));
                return;
            }
        }
    }
    
    public void craftingFinish(final Object out, final String label) {
        final TileEntity te = this.field_145850_b.func_175625_s(this.field_174879_c.func_177979_c(2));
        if (te != null && te instanceof TilePedestal) {
            float dmg = 1.0f;
            if (out instanceof ItemStack) {
                final ItemStack qs = ((ItemStack)out).func_77946_l();
                if (((TilePedestal)te).func_70301_a(0).func_77984_f() && ((TilePedestal)te).func_70301_a(0).func_77951_h()) {
                    dmg = ((TilePedestal)te).func_70301_a(0).func_77952_i() / (float)((TilePedestal)te).func_70301_a(0).func_77958_k();
                    if (qs.func_77984_f() && !qs.func_77951_h()) {
                        qs.func_77964_b((int)(qs.func_77958_k() * dmg));
                    }
                }
                ((TilePedestal)te).setInventorySlotContentsFromInfusion(0, qs);
            }
            else if (out instanceof NBTBase) {
                final ItemStack temp = ((TilePedestal)te).func_70301_a(0);
                final NBTBase tag = (NBTBase)out;
                temp.func_77983_a(label, tag);
                this.syncTile(false);
                te.func_70296_d();
            }
            else if (out instanceof Enchantment) {
                final ItemStack temp = ((TilePedestal)te).func_70301_a(0);
                final Map enchantments = EnchantmentHelper.func_82781_a(temp);
                enchantments.put(out, EnchantmentHelper.func_77506_a((Enchantment)out, temp) + 1);
                EnchantmentHelper.func_82782_a(enchantments, temp);
                this.syncTile(false);
                te.func_70296_d();
            }
            if (this.recipePlayer != null) {
                final EntityPlayer p = this.field_145850_b.func_72924_a(this.recipePlayer);
                if (p != null) {
                    FMLCommonHandler.instance().firePlayerCraftingEvent(p, ((TilePedestal)te).func_70301_a(0), (IInventory)new InventoryFake(this.recipeIngredients));
                }
            }
            this.recipeEssentia = new AspectList();
            this.recipeInstability = 0;
            this.syncTile(false);
            this.func_70296_d();
            this.field_145850_b.func_175641_c(this.field_174879_c.func_177979_c(2), this.field_145850_b.func_180495_p(this.field_174879_c.func_177979_c(2)).func_177230_c(), 12, 0);
            this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, SoundsTC.wand, SoundCategory.BLOCKS, 0.5f, 1.0f);
        }
    }
    
    private void getSurroundings() {
        final Set<Long> stuff = new HashSet<Long>();
        this.pedestals.clear();
        this.tempBlockCount.clear();
        this.problemBlocks.clear();
        this.cycleTime = 10;
        this.stabilityReplenish = 0.0f;
        this.costMult = 1.0f;
        try {
            for (int xx = -8; xx <= 8; ++xx) {
                for (int zz = -8; zz <= 8; ++zz) {
                    final boolean skip = false;
                    for (int yy = -3; yy <= 7; ++yy) {
                        if (xx != 0 || zz != 0) {
                            final int x = this.field_174879_c.func_177958_n() + xx;
                            final int y = this.field_174879_c.func_177956_o() - yy;
                            final int z = this.field_174879_c.func_177952_p() + zz;
                            final BlockPos bp = new BlockPos(x, y, z);
                            final Block bi = this.field_145850_b.func_180495_p(bp).func_177230_c();
                            if (bi instanceof BlockPedestal) {
                                this.pedestals.add(bp);
                            }
                            try {
                                if (bi == Blocks.field_150465_bP || (bi instanceof IInfusionStabiliser && ((IInfusionStabiliser)bi).canStabaliseInfusion(this.func_145831_w(), bp))) {
                                    stuff.add(bp.func_177986_g());
                                }
                            }
                            catch (final Exception ex) {}
                        }
                    }
                }
            }
            while (!stuff.isEmpty()) {
                final Long[] posArray = stuff.toArray(new Long[stuff.size()]);
                if (posArray == null) {
                    break;
                }
                if (posArray[0] == null) {
                    break;
                }
                final long lp = posArray[0];
                try {
                    final BlockPos c1 = BlockPos.func_177969_a(lp);
                    final int x2 = this.field_174879_c.func_177958_n() - c1.func_177958_n();
                    final int z2 = this.field_174879_c.func_177952_p() - c1.func_177952_p();
                    final int x3 = this.field_174879_c.func_177958_n() + x2;
                    final int z3 = this.field_174879_c.func_177952_p() + z2;
                    final BlockPos c2 = new BlockPos(x3, c1.func_177956_o(), z3);
                    final Block sb1 = this.field_145850_b.func_180495_p(c1).func_177230_c();
                    final Block sb2 = this.field_145850_b.func_180495_p(c2).func_177230_c();
                    float amt1 = 0.1f;
                    float amt2 = 0.1f;
                    if (sb1 instanceof IInfusionStabiliserExt) {
                        amt1 = ((IInfusionStabiliserExt)sb1).getStabilizationAmount(this.func_145831_w(), c1);
                    }
                    if (sb2 instanceof IInfusionStabiliserExt) {
                        amt2 = ((IInfusionStabiliserExt)sb2).getStabilizationAmount(this.func_145831_w(), c2);
                    }
                    if (sb1 == sb2 && amt1 == amt2) {
                        if (sb1 instanceof IInfusionStabiliserExt && ((IInfusionStabiliserExt)sb1).hasSymmetryPenalty(this.func_145831_w(), c1, c2)) {
                            this.stabilityReplenish -= ((IInfusionStabiliserExt)sb1).getSymmetryPenalty(this.func_145831_w(), c1);
                            this.problemBlocks.add(c1);
                        }
                        else {
                            this.stabilityReplenish += this.calcDeminishingReturns(sb1, amt1);
                        }
                    }
                    else {
                        this.stabilityReplenish -= Math.max(amt1, amt2);
                        this.problemBlocks.add(c1);
                    }
                    stuff.remove(c2.func_177986_g());
                }
                catch (final Exception ex2) {}
                stuff.remove(lp);
            }
            if (this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(-1, -2, -1)).func_177230_c() instanceof BlockPillar && this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(1, -2, -1)).func_177230_c() instanceof BlockPillar && this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(1, -2, 1)).func_177230_c() instanceof BlockPillar && this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(-1, -2, 1)).func_177230_c() instanceof BlockPillar) {
                if (this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(-1, -2, -1)).func_177230_c() == BlocksTC.pillarAncient && this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(1, -2, -1)).func_177230_c() == BlocksTC.pillarAncient && this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(1, -2, 1)).func_177230_c() == BlocksTC.pillarAncient && this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(-1, -2, 1)).func_177230_c() == BlocksTC.pillarAncient) {
                    --this.cycleTime;
                    this.costMult -= 0.1f;
                    this.stabilityReplenish -= 0.1f;
                }
                if (this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(-1, -2, -1)).func_177230_c() == BlocksTC.pillarEldritch && this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(1, -2, -1)).func_177230_c() == BlocksTC.pillarEldritch && this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(1, -2, 1)).func_177230_c() == BlocksTC.pillarEldritch && this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(-1, -2, 1)).func_177230_c() == BlocksTC.pillarEldritch) {
                    this.cycleTime -= 3;
                    this.costMult += 0.05f;
                    this.stabilityReplenish += 0.2f;
                }
            }
            final int[] xm = { -1, 1, 1, -1 };
            final int[] zm = { -1, -1, 1, 1 };
            for (int a = 0; a < 4; ++a) {
                final Block b = this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(xm[a], -3, zm[a])).func_177230_c();
                if (b == BlocksTC.matrixSpeed) {
                    --this.cycleTime;
                    this.costMult += 0.01f;
                }
                if (b == BlocksTC.matrixCost) {
                    ++this.cycleTime;
                    this.costMult -= 0.02f;
                }
            }
            this.countDelay = this.cycleTime / 2;
            final int apc = 0;
            for (final BlockPos cc : this.pedestals) {
                final boolean items = false;
                final int x4 = this.field_174879_c.func_177958_n() - cc.func_177958_n();
                final int z4 = this.field_174879_c.func_177952_p() - cc.func_177952_p();
                final Block bb = this.field_145850_b.func_180495_p(cc).func_177230_c();
                if (bb == BlocksTC.pedestalEldritch) {
                    this.costMult += 0.0025f;
                }
                if (bb == BlocksTC.pedestalAncient) {
                    this.costMult -= 0.01f;
                }
            }
        }
        catch (final Exception ex3) {}
    }
    
    private float calcDeminishingReturns(final Block b, final float base) {
        float bb = base;
        final int c = this.tempBlockCount.containsKey(b) ? this.tempBlockCount.get(b) : 0;
        if (c > 0) {
            bb *= (float)Math.pow(0.75, c);
        }
        this.tempBlockCount.put(b, c + 1);
        return bb;
    }
    
    @Override
    public boolean onCasterRightClick(final World world, final ItemStack wandstack, final EntityPlayer player, final BlockPos pos, final EnumFacing side, final EnumHand hand) {
        if (world.field_72995_K && this.active && !this.crafting) {
            this.checkSurroundings = true;
        }
        if (!world.field_72995_K && this.active && !this.crafting) {
            this.craftingStart(player);
            return false;
        }
        if (!world.field_72995_K && !this.active && this.validLocation()) {
            world.func_184133_a((EntityPlayer)null, pos, SoundsTC.craftstart, SoundCategory.BLOCKS, 0.5f, 1.0f);
            this.active = true;
            this.syncTile(false);
            this.func_70296_d();
            return false;
        }
        return false;
    }
    
    private void doEffects() {
        if (this.crafting) {
            if (this.craftCount == 0) {
                this.field_145850_b.func_184134_a((double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), SoundsTC.infuserstart, SoundCategory.BLOCKS, 0.5f, 1.0f, false);
            }
            else if (this.craftCount == 0 || this.craftCount % 65 == 0) {
                this.field_145850_b.func_184134_a((double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), SoundsTC.infuser, SoundCategory.BLOCKS, 0.5f, 1.0f, false);
            }
            ++this.craftCount;
            FXDispatcher.INSTANCE.blockRunes(this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o() - 2, this.field_174879_c.func_177952_p(), 0.5f + this.field_145850_b.field_73012_v.nextFloat() * 0.2f, 0.1f, 0.7f + this.field_145850_b.field_73012_v.nextFloat() * 0.3f, 25, -0.03f);
        }
        else if (this.craftCount > 0) {
            this.craftCount -= 2;
            if (this.craftCount < 0) {
                this.craftCount = 0;
            }
            if (this.craftCount > 50) {
                this.craftCount = 50;
            }
        }
        if (this.active && this.startUp != 1.0f) {
            if (this.startUp < 1.0f) {
                this.startUp += Math.max(this.startUp / 10.0f, 0.001f);
            }
            if (this.startUp > 0.999) {
                this.startUp = 1.0f;
            }
        }
        if (!this.active && this.startUp > 0.0f) {
            if (this.startUp > 0.0f) {
                this.startUp -= this.startUp / 10.0f;
            }
            if (this.startUp < 0.001) {
                this.startUp = 0.0f;
            }
        }
        for (final String fxk : this.sourceFX.keySet().toArray(new String[0])) {
            final SourceFX fx = this.sourceFX.get(fxk);
            if (fx.ticks <= 0) {
                this.sourceFX.remove(fxk);
            }
            else {
                if (fx.loc.equals((Object)this.field_174879_c)) {
                    final Entity player = this.field_145850_b.func_73045_a(fx.color);
                    if (player != null) {
                        for (int a = 0; a < 4; ++a) {
                            FXDispatcher.INSTANCE.drawInfusionParticles4(player.field_70165_t + (this.field_145850_b.field_73012_v.nextFloat() - this.field_145850_b.field_73012_v.nextFloat()) * player.field_70130_N, player.func_174813_aQ().field_72338_b + this.field_145850_b.field_73012_v.nextFloat() * player.field_70131_O, player.field_70161_v + (this.field_145850_b.field_73012_v.nextFloat() - this.field_145850_b.field_73012_v.nextFloat()) * player.field_70130_N, this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p());
                        }
                    }
                }
                else {
                    final TileEntity tile = this.field_145850_b.func_175625_s(fx.loc);
                    if (tile instanceof TilePedestal) {
                        final ItemStack is = ((TilePedestal)tile).getSyncedStackInSlot(0);
                        if (is != null && !is.func_190926_b()) {
                            if (this.field_145850_b.field_73012_v.nextInt(3) == 0) {
                                FXDispatcher.INSTANCE.drawInfusionParticles3(fx.loc.func_177958_n() + this.field_145850_b.field_73012_v.nextFloat(), fx.loc.func_177956_o() + this.field_145850_b.field_73012_v.nextFloat() + 1.0f, fx.loc.func_177952_p() + this.field_145850_b.field_73012_v.nextFloat(), this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p());
                            }
                            else {
                                final Item bi = is.func_77973_b();
                                if (bi instanceof ItemBlock) {
                                    for (int a2 = 0; a2 < 4; ++a2) {
                                        FXDispatcher.INSTANCE.drawInfusionParticles2(fx.loc.func_177958_n() + this.field_145850_b.field_73012_v.nextFloat(), fx.loc.func_177956_o() + this.field_145850_b.field_73012_v.nextFloat() + 1.0f, fx.loc.func_177952_p() + this.field_145850_b.field_73012_v.nextFloat(), this.field_174879_c, Block.func_149634_a(bi).func_176223_P(), is.func_77952_i());
                                    }
                                }
                                else {
                                    for (int a2 = 0; a2 < 4; ++a2) {
                                        FXDispatcher.INSTANCE.drawInfusionParticles1(fx.loc.func_177958_n() + 0.4f + this.field_145850_b.field_73012_v.nextFloat() * 0.2f, fx.loc.func_177956_o() + 1.23f + this.field_145850_b.field_73012_v.nextFloat() * 0.2f, fx.loc.func_177952_p() + 0.4f + this.field_145850_b.field_73012_v.nextFloat() * 0.2f, this.field_174879_c, is);
                                    }
                                }
                            }
                        }
                    }
                    else {
                        fx.ticks = 0;
                    }
                }
                final SourceFX sourceFX = fx;
                --sourceFX.ticks;
                this.sourceFX.put(fxk, fx);
            }
        }
        if (this.crafting && this.stability < 0.0f && this.field_145850_b.field_73012_v.nextInt(250) <= Math.abs(this.stability)) {
            FXDispatcher.INSTANCE.spark(this.func_174877_v().func_177958_n() + this.field_145850_b.field_73012_v.nextFloat(), this.func_174877_v().func_177956_o() + this.field_145850_b.field_73012_v.nextFloat(), this.func_174877_v().func_177952_p() + this.field_145850_b.field_73012_v.nextFloat(), 3.0f + this.field_145850_b.field_73012_v.nextFloat() * 2.0f, 0.7f + this.field_145850_b.field_73012_v.nextFloat() * 0.1f, 0.1f, 0.65f + this.field_145850_b.field_73012_v.nextFloat() * 0.1f, 0.8f);
        }
        if (this.active && !this.problemBlocks.isEmpty() && this.field_145850_b.field_73012_v.nextInt(25) == 0) {
            final BlockPos p = this.problemBlocks.get(this.field_145850_b.field_73012_v.nextInt(this.problemBlocks.size()));
            FXDispatcher.INSTANCE.spark(p.func_177958_n() + this.field_145850_b.field_73012_v.nextFloat(), p.func_177956_o() + this.field_145850_b.field_73012_v.nextFloat(), p.func_177952_p() + this.field_145850_b.field_73012_v.nextFloat(), 2.0f + this.field_145850_b.field_73012_v.nextFloat(), 0.7f + this.field_145850_b.field_73012_v.nextFloat() * 0.1f, 0.1f, 0.65f + this.field_145850_b.field_73012_v.nextFloat() * 0.1f, 0.8f);
        }
    }
    
    @Override
    public AspectList getAspects() {
        return this.recipeEssentia;
    }
    
    @Override
    public void setAspects(final AspectList aspects) {
    }
    
    @Override
    public int addToContainer(final Aspect tag, final int amount) {
        return 0;
    }
    
    @Override
    public boolean takeFromContainer(final Aspect tag, final int amount) {
        return false;
    }
    
    @Override
    public boolean takeFromContainer(final AspectList ot) {
        return false;
    }
    
    @Override
    public boolean doesContainerContainAmount(final Aspect tag, final int amount) {
        return false;
    }
    
    @Override
    public boolean doesContainerContain(final AspectList ot) {
        return false;
    }
    
    @Override
    public int containerContains(final Aspect tag) {
        return 0;
    }
    
    @Override
    public boolean doesContainerAccept(final Aspect tag) {
        return true;
    }
    
    public boolean canRenderBreaking() {
        return true;
    }
    
    public String[] getIGogglesText() {
        final float lpc = this.getLossPerCycle();
        if (lpc != 0.0f) {
            return new String[] { TextFormatting.BOLD + I18n.func_74838_a("stability." + this.getStability().name()), TextFormatting.GOLD + "" + TextFormatting.ITALIC + TileInfusionMatrix.myFormatter.format(this.stabilityReplenish) + " " + I18n.func_74838_a("stability.gain"), TextFormatting.RED + "" + I18n.func_74838_a("stability.range") + TextFormatting.ITALIC + TileInfusionMatrix.myFormatter.format(lpc) + " " + I18n.func_74838_a("stability.loss") };
        }
        return new String[] { TextFormatting.BOLD + I18n.func_74838_a("stability." + this.getStability().name()), TextFormatting.GOLD + "" + TextFormatting.ITALIC + TileInfusionMatrix.myFormatter.format(this.stabilityReplenish) + " " + I18n.func_74838_a("stability.gain") };
    }
    
    static {
        TileInfusionMatrix.myFormatter = new DecimalFormat("#######.##");
    }
    
    public class SourceFX
    {
        public BlockPos loc;
        public int ticks;
        public int color;
        public int entity;
        
        public SourceFX(final BlockPos loc, final int ticks, final int color) {
            this.loc = loc;
            this.ticks = ticks;
            this.color = color;
        }
    }
    
    private enum EnumStability
    {
        VERY_STABLE, 
        STABLE, 
        UNSTABLE, 
        VERY_UNSTABLE;
    }
}
