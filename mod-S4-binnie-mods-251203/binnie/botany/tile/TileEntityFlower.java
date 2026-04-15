// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.tile;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.biome.Biome;
import binnie.botany.genetics.EnumFlowerType;
import binnie.botany.api.genetics.IFlowerType;
import binnie.botany.api.genetics.EnumFlowerColor;
import net.minecraft.block.state.IBlockState;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import net.minecraft.world.World;
import binnie.botany.blocks.PlantType;
import binnie.botany.modules.ModuleGardening;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import forestry.api.genetics.ISpeciesType;
import binnie.botany.api.genetics.EnumFlowerStage;
import binnie.botany.api.BotanyAPI;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.network.NetworkManager;
import binnie.botany.api.genetics.IFlowerRoot;
import binnie.botany.api.genetics.IFlowerGenome;
import binnie.botany.api.gardening.EnumSoilType;
import binnie.botany.api.gardening.IGardeningManager;
import binnie.botany.modules.ModuleFlowers;
import java.util.Random;
import net.minecraft.block.Block;
import binnie.botany.api.genetics.IAlleleFlowerSpecies;
import forestry.api.genetics.IIndividual;
import net.minecraftforge.common.EnumPlantType;
import binnie.botany.core.BotanyCore;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import forestry.api.lepidopterology.ButterflyManager;
import binnie.core.BinnieCore;
import net.minecraft.nbt.NBTUtil;
import binnie.botany.genetics.Flower;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.lepidopterology.IButterfly;
import com.mojang.authlib.GameProfile;
import javax.annotation.Nullable;
import binnie.botany.api.genetics.IFlower;
import forestry.api.lepidopterology.IButterflyNursery;
import forestry.api.genetics.IPollinatable;
import net.minecraft.tileentity.TileEntity;

public class TileEntityFlower extends TileEntity implements IPollinatable, IButterflyNursery
{
    @Nullable
    private IFlower flower;
    @Nullable
    private GameProfile owner;
    private int section;
    @Nullable
    private FlowerRenderInfo renderInfo;
    @Nullable
    private IButterfly caterpillar;
    private int matureTime;
    
    public TileEntityFlower() {
        this.flower = null;
        this.section = 0;
        this.renderInfo = null;
        this.matureTime = 0;
    }
    
    public void func_145839_a(final NBTTagCompound nbtCompound) {
        if (nbtCompound.func_74764_b("Flower")) {
            this.flower = new Flower(nbtCompound.func_74775_l("Flower"));
            if (this.flower.getAge() == 0) {
                this.flower.setFlowered(false);
            }
        }
        if (nbtCompound.func_74764_b("section")) {
            this.section = nbtCompound.func_74771_c("section");
        }
        if (nbtCompound.func_74764_b("owner")) {
            this.owner = NBTUtil.func_152459_a(nbtCompound.func_74775_l("owner"));
        }
        if (nbtCompound.func_74764_b("CATER") && BinnieCore.isLepidopteryActive()) {
            this.matureTime = nbtCompound.func_74762_e("caterTime");
            this.caterpillar = ButterflyManager.butterflyRoot.getMember(nbtCompound.func_74775_l("cater"));
        }
        this.readRenderInfo(nbtCompound);
        super.func_145839_a(nbtCompound);
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtCompound) {
        if (this.flower != null) {
            nbtCompound.func_74782_a("Flower", (NBTBase)this.flower.writeToNBT(new NBTTagCompound()));
        }
        if (this.owner != null) {
            final NBTTagCompound nbt = new NBTTagCompound();
            NBTUtil.func_180708_a(nbt, this.owner);
            nbtCompound.func_74782_a("owner", (NBTBase)nbt);
        }
        if (this.caterpillar != null) {
            nbtCompound.func_74768_a("caterTime", this.matureTime);
            final NBTTagCompound subcompound = new NBTTagCompound();
            this.caterpillar.writeToNBT(subcompound);
            nbtCompound.func_74782_a("cater", (NBTBase)subcompound);
        }
        nbtCompound.func_74774_a("section", (byte)this.getSection());
        return super.func_189515_b(nbtCompound);
    }
    
    public void create(final ItemStack stack, @Nullable final GameProfile owner) {
        final IFlower flower = BotanyCore.getFlowerRoot().getMember(stack);
        this.create(flower, owner);
    }
    
    public void create(final IFlower flower, @Nullable final GameProfile owner) {
        this.flower = flower;
        if (flower.getAge() == 0) {
            flower.setFlowered(false);
        }
        this.updateRender(true);
        this.owner = owner;
    }
    
    public EnumPlantType getPlantType() {
        return EnumPlantType.Plains;
    }
    
    @Nullable
    public IIndividual getPollen() {
        return (IIndividual)this.getFlower();
    }
    
    public boolean canMateWith(final IIndividual individual) {
        return this.isBreeding() && individual instanceof IFlower && this.getFlower() != null && this.getFlower().getMate() == null && this.getFlower().hasFlowered() && !this.getFlower().isGeneticEqual(individual);
    }
    
    public void mateWith(final IIndividual individual) {
        if (this.getFlower() == null || !(individual instanceof IFlower)) {
            return;
        }
        final IAlleleFlowerSpecies primary = (IAlleleFlowerSpecies)individual.getGenome().getPrimary();
        final IAlleleFlowerSpecies primary2 = this.getFlower().getGenome().getPrimary();
        if (primary == primary2 || this.field_145850_b.field_73012_v.nextInt(4) == 0) {
            this.getFlower().mate((IFlower)individual);
            this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c);
        }
    }
    
    @Nullable
    public IFlower getFlower() {
        if (this.getSection() <= 0) {
            return this.flower;
        }
        final TileEntity tile = this.field_145850_b.func_175625_s(this.field_174879_c.func_177979_c(this.getSection()));
        if (tile instanceof TileEntityFlower) {
            return ((TileEntityFlower)tile).getFlower();
        }
        return null;
    }
    
    public boolean isBreeding() {
        final Block roots = this.func_145831_w().func_180495_p(this.func_174877_v().func_177977_b()).func_177230_c();
        return BotanyCore.getGardening().isSoil(roots);
    }
    
    public void randomUpdate(final Random rand) {
        if (this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c() != ModuleFlowers.flower) {
            this.func_145843_s();
            return;
        }
        if (this.getSection() > 0) {
            return;
        }
        if (this.flower == null) {
            return;
        }
        if (!this.isBreeding()) {
            return;
        }
        if (this.updateState(rand)) {
            return;
        }
        final IGardeningManager gardening = BotanyCore.getGardening();
        final EnumSoilType soil = gardening.getSoilType(this.field_145850_b, this.field_174879_c.func_177977_b());
        float chanceDispersal = 0.8f;
        chanceDispersal += 0.2f * this.flower.getGenome().getFertility();
        chanceDispersal *= 1.0f + soil.ordinal() * 0.5f;
        float chancePollinate = 1.0f;
        chancePollinate += 0.25f * this.flower.getGenome().getFertility();
        chancePollinate *= 1.0f + soil.ordinal() * 0.5f;
        final float chanceSelfPollinate = 0.2f * chancePollinate;
        this.plantOffspring(rand, chanceDispersal);
        this.mateFlower(rand, chancePollinate, chanceSelfPollinate);
        this.spawnButterflies();
        this.matureCaterpillar();
        this.checkIfDead(false);
        this.updateRender(true);
    }
    
    private void mateFlower(final Random rand, final float chancePollinate, final float chanceSelfPollinate) {
        if (this.field_145850_b.field_73012_v.nextFloat() < chancePollinate && this.flower.hasFlowered() && !this.flower.isWilted()) {
            for (int tries = 0; tries < 4; ++tries) {
                final int x = rand.nextInt(5) - 2;
                final int z = rand.nextInt(5) - 2;
                final TileEntity tile = this.field_145850_b.func_175625_s(this.field_174879_c.func_177982_a(x, 0, z));
                if (tile instanceof IPollinatable && ((IPollinatable)tile).canMateWith((IIndividual)this.getFlower())) {
                    ((IPollinatable)tile).mateWith((IIndividual)this.getFlower());
                }
            }
        }
        if (this.field_145850_b.field_73012_v.nextFloat() < chanceSelfPollinate && this.flower.hasFlowered() && this.flower.getMate() == null) {
            this.mateWith((IIndividual)this.getFlower());
        }
    }
    
    private void plantOffspring(final Random rand, final float chanceDispersal) {
        if (this.field_145850_b.field_73012_v.nextFloat() < chanceDispersal && this.flower.hasFlowered() && !this.flower.isWilted()) {
            final IFlowerGenome mate = this.flower.getMate();
            if (mate != null) {
                boolean dispersed = false;
                for (int tries = 0; tries < 5 && !dispersed; ++tries) {
                    final int x = rand.nextInt(3) - 1;
                    final int z = rand.nextInt(3) - 1;
                    final Block b2 = this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(x, -1, z)).func_177230_c();
                    if (this.field_145850_b.func_175623_d(this.field_174879_c.func_177982_a(x, 0, z)) && BotanyCore.getGardening().isSoil(b2)) {
                        final IFlower offspring = this.flower.getOffspring(this.field_145850_b, this.field_174879_c);
                        if (offspring != null) {
                            BotanyCore.getFlowerRoot().plant(this.field_145850_b, this.field_174879_c.func_177982_a(x, 0, z), offspring, this.getOwner());
                            this.flower.removeMate();
                            dispersed = true;
                        }
                    }
                }
            }
        }
    }
    
    private boolean updateState(final Random rand) {
        float light = (float)this.field_145850_b.func_175699_k(this.field_174879_c);
        if (light < 6.0f) {
            for (int offsetX = -2; offsetX <= 2; ++offsetX) {
                for (int offsetY = -2; offsetY <= 2; ++offsetY) {
                    light -= (this.field_145850_b.func_175710_j(this.field_174879_c.func_177982_a(offsetX, 0, offsetY)) ? 0.0f : 0.5f);
                }
            }
        }
        final IGardeningManager gardening = BotanyCore.getGardening();
        final boolean canTolerate = gardening.canTolerate(this.getFlower(), this.field_145850_b, this.field_174879_c);
        if (rand.nextFloat() < this.getFlower().getGenome().getAgeChance()) {
            if (this.flower.getAge() < 1) {
                if (canTolerate && light > 6.0f) {
                    this.doFlowerAge();
                }
            }
            else {
                this.doFlowerAge();
            }
        }
        if (canTolerate && this.flower.getAge() > 1 && !this.flower.isWilted() && light > 6.0f) {
            this.flower.setFlowered(true);
        }
        if (!canTolerate && this.flower.isWilted() && rand.nextInt(2 + Math.max(this.flower.getAge(), 2)) == 0) {
            this.kill();
            return true;
        }
        if (light < 2.0f && this.flower.isWilted()) {
            this.kill();
            return true;
        }
        if (!canTolerate || light < 1.0f) {
            this.flower.setWilted(true);
        }
        else {
            this.flower.setWilted(false);
        }
        return false;
    }
    
    private void doFlowerAge() {
        this.getFlower().age();
        if (this.getFlower().getAge() == 1) {
            final IFlowerRoot flowerRoot = BotanyCore.getFlowerRoot();
            flowerRoot.onGrowFromSeed(this.field_145850_b, this.field_174879_c);
            if (this.getOwner() != null && this.getFlower() != null) {
                flowerRoot.getBreedingTracker(this.field_145850_b, this.getOwner()).registerBirth((IIndividual)this.getFlower());
            }
        }
    }
    
    private NBTTagCompound writeRenderInfo(final NBTTagCompound tag) {
        if (this.renderInfo != null) {
            final NBTTagCompound nbtRenderInfo = new NBTTagCompound();
            this.renderInfo.writeToNBT(nbtRenderInfo);
            tag.func_74782_a("renderinfo", (NBTBase)nbtRenderInfo);
        }
        return tag;
    }
    
    private void readRenderInfo(final NBTTagCompound tag) {
        if (tag.func_74764_b("renderinfo")) {
            final NBTTagCompound infotag = tag.func_74775_l("renderinfo");
            final FlowerRenderInfo info = new FlowerRenderInfo(infotag);
            this.setRender(info);
        }
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        super.onDataPacket(net, pkt);
        this.readRenderInfo(pkt.func_148857_g());
    }
    
    public NBTTagCompound func_189517_E_() {
        this.updateRender(true);
        return this.writeRenderInfo(super.func_189517_E_());
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        if (this.renderInfo == null && this.getFlower() != null) {
            this.renderInfo = new FlowerRenderInfo(this.getFlower(), this);
        }
        return (this.renderInfo != null) ? new SPacketUpdateTileEntity(this.field_174879_c, 0, this.func_189517_E_()) : null;
    }
    
    public void updateRender(final boolean update) {
        if (update && this.getFlower() != null && this.getFlower().getGenome() != null) {
            final FlowerRenderInfo newInfo = new FlowerRenderInfo(this.getFlower(), this);
            if (!newInfo.equals(this.renderInfo)) {
                this.setRender(newInfo);
            }
        }
        final TileEntity above = this.field_145850_b.func_175625_s(this.field_174879_c.func_177984_a());
        if (above instanceof TileEntityFlower) {
            ((TileEntityFlower)above).updateRender(true);
        }
    }
    
    public int getSection() {
        return this.section;
    }
    
    public void setSection(final int i) {
        this.section = i;
        if (!this.field_145850_b.field_72995_K) {
            this.updateRender(true);
        }
    }
    
    public ItemStack getItemStack() {
        final IFlower flower = this.getFlower();
        if (flower == null) {
            return ItemStack.field_190927_a;
        }
        return BotanyAPI.flowerRoot.getMemberStack((IIndividual)flower, (ISpeciesType)EnumFlowerStage.getStage(flower));
    }
    
    @Nullable
    private TileEntityFlower getRoot() {
        if (this.getSection() == 0) {
            return null;
        }
        final TileEntity tile = this.field_145850_b.func_175625_s(this.field_174879_c.func_177979_c(this.getSection()));
        return (tile instanceof TileEntityFlower) ? ((TileEntityFlower)tile) : null;
    }
    
    public boolean onShear() {
        if (this.getRoot() != null) {
            this.getRoot().onShear();
        }
        if (this.getFlower() == null || this.getFlower().getAge() <= 1) {
            return false;
        }
        final Random rand = new Random();
        final IFlower cutting = (IFlower)this.getFlower().copy();
        cutting.setAge(0);
        final ItemStack cuttingStack = BotanyCore.getFlowerRoot().getMemberStack((IIndividual)cutting, (ISpeciesType)EnumFlowerStage.SEED);
        final float f = 0.7f;
        final double xPos = rand.nextFloat() * f + (1.0f - f) * 0.5;
        final double yPos = rand.nextFloat() * f + (1.0f - f) * 0.5;
        final double zPos = rand.nextFloat() * f + (1.0f - f) * 0.5;
        final EntityItem entityItem = new EntityItem(this.field_145850_b, this.field_174879_c.func_177958_n() + xPos, this.field_174879_c.func_177956_o() + yPos, this.field_174879_c.func_177952_p() + zPos, cuttingStack);
        entityItem.func_174867_a(10);
        this.field_145850_b.func_72838_d((Entity)entityItem);
        for (int maxAge = this.getFlower().getMaxAge(), i = 0; i < maxAge; ++i) {
            if (rand.nextBoolean()) {
                this.getFlower().age();
                if (this.checkIfDead(true)) {
                    return true;
                }
            }
        }
        return true;
    }
    
    public boolean checkIfDead(final boolean wasCut) {
        if (this.getSection() != 0) {
            return this.getRoot().checkIfDead(wasCut);
        }
        final EnumSoilType soil = BotanyCore.getGardening().getSoilType(this.field_145850_b, this.field_174879_c);
        final int maxAge = (int)(this.flower.getMaxAge() * (1.0f + soil.ordinal() * 0.25f));
        if (this.flower.getAge() > maxAge) {
            if (!wasCut && this.flower.getMate() != null) {
                this.field_145850_b.func_175698_g(this.field_174879_c);
                final IFlower offspring = this.flower.getOffspring(this.field_145850_b, this.field_174879_c.func_177977_b());
                final TileEntity above = this.field_145850_b.func_175625_s(this.field_174879_c.func_177984_a());
                if (above instanceof TileEntityFlower) {
                    this.field_145850_b.func_175698_g(this.field_174879_c.func_177984_a());
                }
                BotanyCore.getFlowerRoot().plant(this.field_145850_b, this.field_174879_c, offspring, this.getOwner());
            }
            else {
                this.kill();
            }
            return true;
        }
        return false;
    }
    
    public void kill() {
        if (this.flower.getAge() > 0) {
            this.field_145850_b.func_180501_a(this.field_174879_c, ModuleGardening.plant.func_176203_a(PlantType.DEAD_FLOWER.ordinal()), 2);
        }
        else {
            this.field_145850_b.func_175698_g(this.field_174879_c);
        }
        for (int i = 1; this.field_145850_b.func_175625_s(this.field_174879_c.func_177981_b(i)) instanceof TileEntityFlower; ++i) {
            this.field_145850_b.func_175698_g(this.field_174879_c.func_177981_b(i));
        }
    }
    
    public boolean onBonemeal() {
        if (this.getFlower() == null) {
            return false;
        }
        if (!this.isBreeding()) {
            return false;
        }
        if (this.getFlower().isWilted()) {
            return false;
        }
        if (this.getFlower().getAge() > 1 && !this.getFlower().hasFlowered()) {
            this.getFlower().setFlowered(true);
        }
        this.checkIfDead(false);
        this.updateRender(true);
        return true;
    }
    
    @Nullable
    public GameProfile getOwner() {
        return this.owner;
    }
    
    public void setOwner(final GameProfile ownerName) {
        this.owner = ownerName;
    }
    
    public void spawnButterflies() {
    }
    
    private void attemptButterflySpawn(final World world, final IButterfly butterfly, final double x, final double y, final double z) {
        if (BinnieCore.isLepidopteryActive()) {
            ButterflyManager.butterflyRoot.spawnButterflyInWorld(world, butterfly.copy(), x, y + 0.10000000149011612, z);
        }
    }
    
    public GameProfile getOwnerName() {
        return this.getOwner();
    }
    
    public EnumTemperature getTemperature() {
        return EnumTemperature.getFromValue(this.field_145850_b.func_180494_b(this.func_174877_v()).func_185353_n());
    }
    
    public EnumHumidity getHumidity() {
        return EnumHumidity.getFromValue(this.field_145850_b.func_180494_b(this.func_174877_v()).func_76727_i());
    }
    
    @Nullable
    public IButterfly getCaterpillar() {
        return this.caterpillar;
    }
    
    public void setCaterpillar(@Nullable final IButterfly butterfly) {
        this.caterpillar = butterfly;
        this.matureTime = 0;
    }
    
    public IIndividual getNanny() {
        return (IIndividual)this.getFlower();
    }
    
    public boolean canNurse(final IButterfly butterfly) {
        return this.getFlower() != null && !this.getFlower().isWilted() && this.getFlower().getAge() > 1;
    }
    
    private void matureCaterpillar() {
    }
    
    public void setRender(final FlowerRenderInfo render) {
        this.renderInfo = render;
        this.section = this.renderInfo.getSection();
        if (!this.field_145850_b.field_72995_K) {
            final IBlockState blockState = this.field_145850_b.func_180495_p(this.field_174879_c);
            this.field_145850_b.func_184138_a(this.field_174879_c, blockState, blockState, 0);
        }
        else {
            this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c);
        }
    }
    
    public int getAge() {
        return (this.renderInfo == null) ? 1 : this.renderInfo.getAge();
    }
    
    public int getRenderSection() {
        return (this.renderInfo == null) ? 1 : this.renderInfo.getSection();
    }
    
    public boolean isWilted() {
        return this.renderInfo != null && this.renderInfo.isWilted();
    }
    
    public boolean isFlowered() {
        return this.renderInfo == null || this.renderInfo.isFlowered();
    }
    
    public int getPrimaryColour() {
        return (this.renderInfo == null) ? EnumFlowerColor.Red.getFlowerColorAllele().getColor(false) : this.renderInfo.getPrimary().getColor(this.isWilted());
    }
    
    public int getSecondaryColour() {
        return (this.renderInfo == null) ? EnumFlowerColor.Red.getFlowerColorAllele().getColor(false) : this.renderInfo.getSecondary().getColor(this.isWilted());
    }
    
    public int getStemColour() {
        return (this.renderInfo == null) ? EnumFlowerColor.Green.getFlowerColorAllele().getColor(false) : this.renderInfo.getStem().getColor(this.isWilted());
    }
    
    public IFlowerType getType() {
        return (this.renderInfo == null) ? EnumFlowerType.POPPY : this.renderInfo.getType();
    }
    
    public Biome getBiome() {
        return this.func_145831_w().func_180494_b(this.func_174877_v());
    }
    
    public BlockPos getCoordinates() {
        return this.func_174877_v();
    }
    
    public boolean isPollinated() {
        return this.isBreeding();
    }
    
    public World getWorldObj() {
        return this.field_145850_b;
    }
}
