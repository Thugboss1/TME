// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics;

import java.util.Collection;
import net.minecraft.nbt.NBTBase;
import forestry.core.utils.PlayerUtil;
import net.minecraft.item.Item;
import com.mojang.authlib.GameProfile;
import forestry.api.genetics.IBreedingTracker;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import forestry.api.genetics.IAlleleSpecies;
import net.minecraft.util.text.TextFormatting;
import java.util.Locale;
import forestry.core.genetics.mutations.EnumMutateChance;
import java.util.ArrayList;
import java.util.Iterator;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.AlleleManager;
import forestry.api.genetics.IMutation;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.genetics.ISpeciesRoot;
import forestry.core.utils.NetworkUtil;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import forestry.core.utils.Translator;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import forestry.core.items.ItemForestry;

public class ItemResearchNote extends ItemForestry
{
    public ItemResearchNote() {
        this.func_77637_a((CreativeTabs)null);
    }
    
    public String func_77653_i(final ItemStack itemstack) {
        final ResearchNote note = new ResearchNote(itemstack.func_77978_p());
        String researcherName;
        if (note.researcher == null) {
            researcherName = "Sengir";
        }
        else {
            researcherName = note.researcher.getName();
        }
        return Translator.translateToLocalFormatted(this.func_77667_c(itemstack) + ".name", researcherName);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack itemstack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        super.func_77624_a(itemstack, world, list, flag);
        final ResearchNote note = new ResearchNote(itemstack.func_77978_p());
        note.addTooltip(list);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final ItemStack heldItem = playerIn.func_184586_b(handIn);
        if (worldIn.field_72995_K) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)heldItem);
        }
        final ResearchNote note = new ResearchNote(heldItem.func_77978_p());
        if (note.registerResults(worldIn, playerIn)) {
            playerIn.field_71071_by.func_70298_a(playerIn.field_71071_by.field_70461_c, 1);
            NetworkUtil.inventoryChangeNotify(playerIn);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)heldItem);
    }
    
    public enum EnumNoteType
    {
        NONE, 
        MUTATION, 
        SPECIES;
        
        public static final EnumNoteType[] VALUES;
        
        @Nullable
        private static IMutation getEncodedMutation(final ISpeciesRoot root, final NBTTagCompound compound) {
            final IAllele allele0 = AlleleManager.alleleRegistry.getAllele(compound.func_74779_i("AL0"));
            final IAllele allele2 = AlleleManager.alleleRegistry.getAllele(compound.func_74779_i("AL1"));
            if (allele0 == null || allele2 == null) {
                return null;
            }
            IAllele result = null;
            if (compound.func_74764_b("RST")) {
                result = AlleleManager.alleleRegistry.getAllele(compound.func_74779_i("RST"));
            }
            IMutation encoded = null;
            for (final IMutation mutation : root.getCombinations(allele0)) {
                if (mutation.isPartner(allele2) && (result == null || mutation.getTemplate()[0].getUID().equals(result.getUID()))) {
                    encoded = mutation;
                    break;
                }
            }
            return encoded;
        }
        
        public List<String> getTooltip(final NBTTagCompound compound) {
            final List<String> tooltips = new ArrayList<String>();
            if (this == EnumNoteType.NONE) {
                return tooltips;
            }
            if (this == EnumNoteType.MUTATION) {
                final ISpeciesRoot root = AlleleManager.alleleRegistry.getSpeciesRoot(compound.func_74779_i("ROT"));
                if (root == null) {
                    return tooltips;
                }
                final IMutation encoded = getEncodedMutation(root, compound);
                if (encoded == null) {
                    return tooltips;
                }
                final String species1 = encoded.getAllele0().getAlleleName();
                final String species2 = encoded.getAllele1().getAlleleName();
                final String mutationChanceKey = EnumMutateChance.rateChance(encoded.getBaseChance()).toString().toLowerCase(Locale.ENGLISH);
                final String mutationChance = Translator.translateToLocal("for.researchNote.chance." + mutationChanceKey);
                final String speciesResult = encoded.getTemplate()[root.getSpeciesChromosomeType().ordinal()].getAlleleName();
                tooltips.add(Translator.translateToLocal("for.researchNote.discovery.0"));
                tooltips.add(Translator.translateToLocal("for.researchNote.discovery.1").replace("%SPEC1", species1).replace("%SPEC2", species2));
                tooltips.add(Translator.translateToLocalFormatted("for.researchNote.discovery.2", mutationChance));
                tooltips.add(Translator.translateToLocalFormatted("for.researchNote.discovery.3", speciesResult));
                if (!encoded.getSpecialConditions().isEmpty()) {
                    for (final String line : encoded.getSpecialConditions()) {
                        tooltips.add(TextFormatting.GOLD + line);
                    }
                }
            }
            else if (this == EnumNoteType.SPECIES) {
                final IAlleleSpecies allele0 = (IAlleleSpecies)AlleleManager.alleleRegistry.getAllele(compound.func_74779_i("AL0"));
                if (allele0 == null) {
                    return tooltips;
                }
                final ISpeciesRoot root2 = AlleleManager.alleleRegistry.getSpeciesRoot(compound.func_74779_i("ROT"));
                if (root2 == null) {
                    return tooltips;
                }
                tooltips.add("researchNote.discovered.0");
                tooltips.add(Translator.translateToLocalFormatted("for.researchNote.discovered.1", allele0.getAlleleName(), allele0.getBinomial()));
            }
            return tooltips;
        }
        
        public boolean registerResults(final World world, final EntityPlayer player, final NBTTagCompound compound) {
            if (this == EnumNoteType.NONE) {
                return false;
            }
            if (this != EnumNoteType.MUTATION) {
                return false;
            }
            final ISpeciesRoot root = AlleleManager.alleleRegistry.getSpeciesRoot(compound.func_74779_i("ROT"));
            if (root == null) {
                return false;
            }
            final IMutation encoded = getEncodedMutation(root, compound);
            if (encoded == null) {
                return false;
            }
            final IBreedingTracker tracker = encoded.getRoot().getBreedingTracker(world, player.func_146103_bH());
            if (tracker.isResearched(encoded)) {
                player.func_145747_a((ITextComponent)new TextComponentTranslation("for.chat.cannotmemorizeagain", new Object[0]));
                return false;
            }
            final IAlleleSpecies species0 = encoded.getAllele0();
            final IAlleleSpecies species2 = encoded.getAllele1();
            final IAlleleSpecies speciesResult = (IAlleleSpecies)encoded.getTemplate()[root.getSpeciesChromosomeType().ordinal()];
            tracker.registerSpecies(species0);
            tracker.registerSpecies(species2);
            tracker.registerSpecies(speciesResult);
            tracker.researchMutation(encoded);
            player.func_145747_a((ITextComponent)new TextComponentTranslation("for.chat.memorizednote", new Object[0]));
            player.func_145747_a((ITextComponent)new TextComponentTranslation("for.chat.memorizednote2", new Object[] { TextFormatting.GRAY + species0.getAlleleName(), TextFormatting.GRAY + species2.getAlleleName(), TextFormatting.GREEN + speciesResult.getAlleleName() }));
            return true;
        }
        
        public static ResearchNote createMutationNote(final GameProfile researcher, final IMutation mutation) {
            final NBTTagCompound compound = new NBTTagCompound();
            compound.func_74778_a("ROT", mutation.getRoot().getUID());
            compound.func_74778_a("AL0", mutation.getAllele0().getUID());
            compound.func_74778_a("AL1", mutation.getAllele1().getUID());
            compound.func_74778_a("RST", mutation.getTemplate()[0].getUID());
            return new ResearchNote(researcher, EnumNoteType.MUTATION, compound);
        }
        
        public static ItemStack createMutationNoteStack(final Item item, final GameProfile researcher, final IMutation mutation) {
            final ResearchNote note = createMutationNote(researcher, mutation);
            final NBTTagCompound compound = new NBTTagCompound();
            note.writeToNBT(compound);
            final ItemStack created = new ItemStack(item);
            created.func_77982_d(compound);
            return created;
        }
        
        public static ResearchNote createSpeciesNote(final GameProfile researcher, final IAlleleSpecies species) {
            final NBTTagCompound compound = new NBTTagCompound();
            compound.func_74778_a("ROT", species.getRoot().getUID());
            compound.func_74778_a("AL0", species.getUID());
            return new ResearchNote(researcher, EnumNoteType.SPECIES, compound);
        }
        
        public static ItemStack createSpeciesNoteStack(final Item item, final GameProfile researcher, final IAlleleSpecies species) {
            final ResearchNote note = createSpeciesNote(researcher, species);
            final NBTTagCompound compound = new NBTTagCompound();
            note.writeToNBT(compound);
            final ItemStack created = new ItemStack(item);
            created.func_77982_d(compound);
            return created;
        }
        
        static {
            VALUES = values();
        }
    }
    
    public static class ResearchNote
    {
        @Nullable
        private final GameProfile researcher;
        private final EnumNoteType type;
        private final NBTTagCompound inner;
        
        public ResearchNote(final GameProfile researcher, final EnumNoteType type, final NBTTagCompound inner) {
            this.researcher = researcher;
            this.type = type;
            this.inner = inner;
        }
        
        public ResearchNote(@Nullable final NBTTagCompound compound) {
            if (compound != null) {
                if (compound.func_74764_b("res")) {
                    this.researcher = PlayerUtil.readGameProfileFromNBT(compound.func_74775_l("res"));
                }
                else {
                    this.researcher = null;
                }
                this.type = EnumNoteType.VALUES[compound.func_74771_c("TYP")];
                this.inner = compound.func_74775_l("INN");
            }
            else {
                this.type = EnumNoteType.NONE;
                this.researcher = null;
                this.inner = new NBTTagCompound();
            }
        }
        
        public NBTTagCompound writeToNBT(final NBTTagCompound compound) {
            if (this.researcher != null) {
                final NBTTagCompound nbt = new NBTTagCompound();
                PlayerUtil.writeGameProfile(nbt, this.researcher);
                compound.func_74782_a("res", (NBTBase)nbt);
            }
            compound.func_74774_a("TYP", (byte)this.type.ordinal());
            compound.func_74782_a("INN", (NBTBase)this.inner);
            return compound;
        }
        
        public void addTooltip(final List<String> list) {
            final List<String> tooltips = this.type.getTooltip(this.inner);
            if (tooltips.size() <= 0) {
                list.add(TextFormatting.ITALIC + TextFormatting.RED.toString() + Translator.translateToLocal("for.researchNote.error.0"));
                list.add(Translator.translateToLocal("for.researchNote.error.1"));
                return;
            }
            list.addAll(tooltips);
        }
        
        public boolean registerResults(final World world, final EntityPlayer player) {
            return this.type.registerResults(world, player, this.inner);
        }
    }
}
