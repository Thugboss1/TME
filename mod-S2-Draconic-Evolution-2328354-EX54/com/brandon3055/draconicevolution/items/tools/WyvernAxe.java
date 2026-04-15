// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items.tools;

import com.brandon3055.brandonscore.inventory.InventoryDynamic;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import com.brandon3055.draconicevolution.entity.EntityLootCore;
import com.brandon3055.draconicevolution.lib.DESoundHandler;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.world.WorldServer;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.brandonscore.lib.Vec3D;
import com.brandon3055.draconicevolution.client.DEParticles;
import com.brandon3055.draconicevolution.api.itemconfig.ToolConfigHelper;
import com.brandon3055.draconicevolution.utils.LogHelper;
import com.brandon3055.draconicevolution.utils.DETextures;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.brandon3055.brandonscore.lib.PairKV;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import com.brandon3055.brandonscore.handlers.IProcess;
import com.brandon3055.brandonscore.handlers.ProcessHandler;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.draconicevolution.api.itemconfig.IItemConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.BooleanConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.ItemConfigFieldRegistry;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemStack;
import java.util.Set;

public class WyvernAxe extends MiningToolBase
{
    public WyvernAxe(final Set effectiveBlocks) {
        super(effectiveBlocks);
    }
    
    public WyvernAxe() {
        super(WyvernAxe.AXE_OVERRIDES);
        this.setHarvestLevel("axe", 10);
    }
    
    @Override
    public double getBaseMinSpeedConfig() {
        return ToolStats.WYV_AXE_MINING_SPEED;
    }
    
    @Override
    public int getBaseMinAOEConfig() {
        return ToolStats.BASE_WYVERN_MINING_AOE;
    }
    
    @Override
    public double getBaseAttackSpeedConfig() {
        return ToolStats.WYV_AXE_ATTACK_SPEED;
    }
    
    @Override
    public double getBaseAttackDamageConfig() {
        return ToolStats.WYV_AXE_ATTACK_DAMAGE;
    }
    
    @Override
    public void loadEnergyStats() {
        this.setEnergyStats(ToolStats.WYVERN_BASE_CAPACITY, 512000, 0);
    }
    
    public EnumAction func_77661_b(final ItemStack stack) {
        return EnumAction.BOW;
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 7000;
    }
    
    @Override
    public int getMaxUpgradeLevel(final ItemStack stack, final String upgrade) {
        return 2;
    }
    
    @Override
    public int getToolTier(final ItemStack stack) {
        return 0;
    }
    
    @Override
    public ItemConfigFieldRegistry getFields(final ItemStack stack, final ItemConfigFieldRegistry registry) {
        registry.register(stack, new BooleanConfigField("showHarvestIndicator", true, "config.field.showHarvestIndicator.description"));
        return super.getFields(stack, registry);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (world.func_180495_p(pos).func_177230_c().isWood((IBlockAccess)world, pos) && !player.func_70093_af()) {
            player.func_184598_c(hand);
            if (!world.field_72995_K) {
                final SelectionController controller = new SelectionController(player, stack, pos, true, 2, this);
                ProcessHandler.addProcess((IProcess)controller);
            }
            return EnumActionResult.PASS;
        }
        return super.func_180614_a(player, world, pos, hand, facing, hitX, hitY, hitZ);
    }
    
    public void func_77615_a(final ItemStack stack, final World worldIn, final EntityLivingBase entityLiving, final int timeLeft) {
        super.func_77615_a(stack, worldIn, entityLiving, timeLeft);
    }
    
    protected static boolean isTree(final World world, final BlockPos pos) {
        final IBlockState blockState = world.func_180495_p(pos);
        if (!blockState.func_177230_c().isWood((IBlockAccess)world, pos)) {
            return false;
        }
        int treeTop = 0;
        for (int y = 0; y <= 50; ++y) {
            final IBlockState state = world.func_180495_p(pos.func_177982_a(0, y, 0));
            if (!state.func_177230_c().isWood((IBlockAccess)world, pos.func_177982_a(0, y, 0)) && !state.func_177230_c().isLeaves(state, (IBlockAccess)world, pos.func_177982_a(0, y, 0))) {
                treeTop = y;
                break;
            }
        }
        final Iterable<BlockPos> list = BlockPos.func_177980_a(pos.func_177982_a(-1, 0, -1), pos.func_177982_a(1, treeTop, 1));
        int leaves = 0;
        for (final BlockPos checkPos : list) {
            final IBlockState state2 = world.func_180495_p(checkPos);
            if (state2.func_177230_c().isLeaves(state2, (IBlockAccess)world, checkPos) && ++leaves >= 3) {
                return true;
            }
        }
        return false;
    }
    
    protected int getHarvestRange() {
        return 1;
    }
    
    protected int getMaxHarvest() {
        return 512;
    }
    
    public PairKV<TextureAtlasSprite, ResourceLocation> getModels(final ItemStack stack) {
        return (PairKV<TextureAtlasSprite, ResourceLocation>)new PairKV((Object)DETextures.WYVERN_AXE, (Object)new ResourceLocation("draconicevolution", "models/item/tools/wyvern_axe.obj"));
    }
    
    private static class SelectionController implements IProcess, CollectorCallBack
    {
        private final EntityPlayer player;
        private final ItemStack stack;
        private final WyvernAxe axe;
        private final EnumHand hand;
        private boolean isDead;
        private TreeCollector collector;
        private boolean hasFinished;
        private boolean showHarvest;
        
        public SelectionController(final EntityPlayer player, final ItemStack stack, final BlockPos clicked, final boolean breakDown, final int connectRad, final WyvernAxe axe) {
            this.isDead = false;
            this.hasFinished = false;
            this.showHarvest = false;
            this.player = player;
            this.stack = stack;
            this.axe = axe;
            (this.collector = new TreeCollector(player.field_70170_p, breakDown, connectRad, stack, player, axe)).setCollectionCallback(this);
            this.collector.collectTree(clicked);
            this.hand = player.func_184600_cs();
            LogHelper.dev((Object)"StartSelector");
            this.showHarvest = ToolConfigHelper.getBooleanField("showHarvestIndicator", stack);
        }
        
        public void call(final BlockPos pos) {
            if (this.showHarvest) {
                BCEffectHandler.spawnFX(DEParticles.AXE_SELECTION, this.player.field_70170_p, new Vec3D(pos), new Vec3D(), 64.0, new int[0]);
            }
        }
        
        public void updateProcess() {
            if (!this.player.func_70089_S() || this.player.func_184586_b(this.hand) != this.stack || this.collector.collected >= this.axe.getMaxHarvest() || this.collector.isCollectionComplete()) {
                this.collector.killCollector();
                LogHelper.dev((Object)("Finish " + this.collector.collected));
                this.finishHarvest();
                return;
            }
            if (this.player.func_184587_cr() && this.player.func_184607_cu() == this.stack) {
                return;
            }
            this.finishHarvest();
        }
        
        public boolean isDead() {
            return this.isDead;
        }
        
        private void finishHarvest() {
            if (this.hasFinished || !(this.player.field_70170_p instanceof WorldServer)) {
                return;
            }
            DESoundHandler.playSoundFromServer(this.player.field_70170_p, this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, SoundEvents.field_187604_bf, SoundCategory.PLAYERS, 1.0f, 0.9f + this.player.field_70170_p.field_73012_v.nextFloat() * 0.2f, false, 16.0);
            if (!this.collector.isCollectionComplete()) {
                this.collector.killCollector();
            }
            this.axe.modifyEnergy(this.stack, -this.collector.energyUsed);
            this.collector.energyUsed = 0;
            this.hasFinished = true;
            final InventoryDynamic inventory = this.collector.getCollected();
            if (inventory.func_70302_i_() > 2) {
                final EntityLootCore lootCore = new EntityLootCore(this.player.field_70170_p, inventory);
                lootCore.func_70107_b(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v);
                this.player.field_70170_p.func_72838_d((Entity)lootCore);
            }
            else {
                for (int i = 0; i < inventory.func_70302_i_(); ++i) {
                    final ItemStack s = inventory.func_70304_b(i);
                    if (s != null) {
                        final EntityItem item = new EntityItem(this.player.field_70170_p, this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, s);
                        this.player.field_70170_p.func_72838_d((Entity)item);
                    }
                }
            }
            this.isDead = true;
        }
    }
}
