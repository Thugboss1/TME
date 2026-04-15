// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.core;

import thecodex6824.thaumicaugmentation.core.transformer.TransformerRunicShieldingAllowBaublesCap;
import thecodex6824.thaumicaugmentation.core.transformer.TransformerVoidRobesArmorBarFix;
import thecodex6824.thaumicaugmentation.core.transformer.TransformerTCBlueprintCrashFix;
import thecodex6824.thaumicaugmentation.core.transformer.TransformerEldritchGuardianFog;
import thecodex6824.thaumicaugmentation.core.transformer.TransformerBaubleSlotChanged;
import thecodex6824.thaumicaugmentation.core.transformer.TransformerInfusionLeftoverItems;
import thecodex6824.thaumicaugmentation.core.transformer.TransformerRenderEntities;
import thecodex6824.thaumicaugmentation.core.transformer.TransformerTCRobesElytraFlapping;
import thecodex6824.thaumicaugmentation.core.transformer.TransformerBipedRotationCustomTCArmor;
import thecodex6824.thaumicaugmentation.core.transformer.TransformerBipedRotationVanilla;
import thecodex6824.thaumicaugmentation.core.transformer.TransformerUpdateElytra;
import thecodex6824.thaumicaugmentation.core.transformer.TransformerElytraServerCheck;
import thecodex6824.thaumicaugmentation.core.transformer.TransformerElytraClientCheck;
import thecodex6824.thaumicaugmentation.core.transformer.TransformerThaumostaticHarnessSprintCheck;
import thecodex6824.thaumicaugmentation.core.transformer.TransformerWardBlockTaintImmunity;
import thecodex6824.thaumicaugmentation.core.transformer.TransformerWardBlockNoVillagerFarming;
import thecodex6824.thaumicaugmentation.core.transformer.TransformerWardBlockNoSheepGrazing;
import thecodex6824.thaumicaugmentation.core.transformer.TransformerWardBlockNoRabbitSnacking;
import thecodex6824.thaumicaugmentation.core.transformer.TransformerWardBlockNoEndermanPickup;
import thecodex6824.thaumicaugmentation.core.transformer.TransformerWardBlockRandomTick;
import thecodex6824.thaumicaugmentation.core.transformer.TransformerWardBlockFireEncouragement;
import thecodex6824.thaumicaugmentation.core.transformer.TransformerWardBlockFlammability;
import thecodex6824.thaumicaugmentation.core.transformer.TransformerWardBlockResistance;
import thecodex6824.thaumicaugmentation.core.transformer.TransformerWardBlockHardness;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;
import java.util.Iterator;
import thecodex6824.thaumicaugmentation.core.transformer.ITransformer;
import java.util.ArrayList;
import net.minecraft.launchwrapper.IClassTransformer;

public class TATransformer implements IClassTransformer
{
    private static final ArrayList<ITransformer> TRANSFORMERS;
    
    private boolean isTransformNeeded(final String transformedName) {
        if (!ThaumicAugmentationCore.isEnabled()) {
            return false;
        }
        for (final ITransformer t : TATransformer.TRANSFORMERS) {
            if (t.isTransformationNeeded(transformedName)) {
                return true;
            }
        }
        return false;
    }
    
    public byte[] transform(final String name, final String transformedName, final byte[] basicClass) {
        if (this.isTransformNeeded(transformedName)) {
            final ClassNode node = new ClassNode();
            final ClassReader reader = new ClassReader(basicClass);
            reader.accept((ClassVisitor)node, 0);
            boolean didSomething = false;
            boolean computeFrames = false;
            for (final ITransformer transformer : TATransformer.TRANSFORMERS) {
                if (transformer.isTransformationNeeded(transformedName)) {
                    if (ThaumicAugmentationCore.getExcludedTransformers().contains(transformer.getClass().getName())) {
                        ThaumicAugmentationCore.getLogger().info("Excluding transformer {} due to config request", (Object)transformer.getClass().getName());
                    }
                    else if (!transformer.transform(node, name, transformedName)) {
                        ThaumicAugmentationCore.getLogger().error("A class transformer has failed! This is probably very bad...");
                        ThaumicAugmentationCore.getLogger().error("Class: " + transformedName + ", Transformer: " + transformer.getClass());
                        if (transformer.getRaisedException() != null) {
                            ThaumicAugmentationCore.getLogger().error("Additional information: ", (Throwable)transformer.getRaisedException());
                            throw transformer.getRaisedException();
                        }
                        throw new RuntimeException();
                    }
                    else {
                        didSomething = true;
                        computeFrames |= transformer.needToComputeFrames();
                    }
                }
            }
            if (didSomething) {
                final ClassWriter writer = computeFrames ? new ClassWriter(2) {
                    protected String getCommonSuperClass(final String type1, final String type2) {
                        return "java/lang/Object";
                    }
                } : new ClassWriter(1);
                node.accept((ClassVisitor)writer);
                ThaumicAugmentationCore.getLogger().info("Successfully transformed class " + transformedName);
                return writer.toByteArray();
            }
        }
        return basicClass;
    }
    
    static {
        (TRANSFORMERS = new ArrayList<ITransformer>()).add(new TransformerWardBlockHardness());
        TATransformer.TRANSFORMERS.add(new TransformerWardBlockResistance());
        TATransformer.TRANSFORMERS.add(new TransformerWardBlockFlammability());
        TATransformer.TRANSFORMERS.add(new TransformerWardBlockFireEncouragement());
        TATransformer.TRANSFORMERS.add(new TransformerWardBlockRandomTick());
        TATransformer.TRANSFORMERS.add(new TransformerWardBlockNoEndermanPickup());
        TATransformer.TRANSFORMERS.add(new TransformerWardBlockNoRabbitSnacking());
        TATransformer.TRANSFORMERS.add(new TransformerWardBlockNoSheepGrazing());
        TATransformer.TRANSFORMERS.add(new TransformerWardBlockNoVillagerFarming());
        TATransformer.TRANSFORMERS.add(new TransformerWardBlockTaintImmunity());
        TATransformer.TRANSFORMERS.add(new TransformerThaumostaticHarnessSprintCheck());
        TATransformer.TRANSFORMERS.add(new TransformerElytraClientCheck());
        TATransformer.TRANSFORMERS.add(new TransformerElytraServerCheck());
        TATransformer.TRANSFORMERS.add(new TransformerUpdateElytra());
        TATransformer.TRANSFORMERS.add(new TransformerBipedRotationVanilla());
        TATransformer.TRANSFORMERS.add(new TransformerBipedRotationCustomTCArmor());
        TATransformer.TRANSFORMERS.add(new TransformerTCRobesElytraFlapping());
        TATransformer.TRANSFORMERS.add(new TransformerRenderEntities());
        TATransformer.TRANSFORMERS.add(new TransformerInfusionLeftoverItems());
        TATransformer.TRANSFORMERS.add(new TransformerBaubleSlotChanged());
        TATransformer.TRANSFORMERS.add(new TransformerEldritchGuardianFog());
        TATransformer.TRANSFORMERS.add(new TransformerTCBlueprintCrashFix());
        TATransformer.TRANSFORMERS.add(new TransformerVoidRobesArmorBarFix());
        TATransformer.TRANSFORMERS.add(new TransformerRunicShieldingAllowBaublesCap());
    }
}
