// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin.header;

import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.HashMap;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmBytecodeBinaryVersion;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;

public class ReadKotlinClassHeaderAnnotationVisitor implements KotlinJvmBinaryClass.AnnotationVisitor
{
    private static final boolean IGNORE_OLD_METADATA;
    private static final Map<ClassId, KotlinClassHeader.Kind> HEADER_KINDS;
    private int[] metadataVersionArray;
    private JvmBytecodeBinaryVersion bytecodeVersion;
    private String extraString;
    private int extraInt;
    private String packageName;
    private String[] data;
    private String[] strings;
    private String[] incompatibleData;
    private KotlinClassHeader.Kind headerKind;
    
    public ReadKotlinClassHeaderAnnotationVisitor() {
        this.metadataVersionArray = null;
        this.bytecodeVersion = null;
        this.extraString = null;
        this.extraInt = 0;
        this.packageName = null;
        this.data = null;
        this.strings = null;
        this.incompatibleData = null;
        this.headerKind = null;
    }
    
    @Nullable
    public KotlinClassHeader createHeader() {
        if (this.headerKind == null || this.metadataVersionArray == null) {
            return null;
        }
        final JvmMetadataVersion metadataVersion = new JvmMetadataVersion(this.metadataVersionArray, (this.extraInt & 0x8) != 0x0);
        if (!metadataVersion.isCompatible()) {
            this.incompatibleData = this.data;
            this.data = null;
        }
        else if (this.shouldHaveData() && this.data == null) {
            return null;
        }
        return new KotlinClassHeader(this.headerKind, metadataVersion, (this.bytecodeVersion != null) ? this.bytecodeVersion : JvmBytecodeBinaryVersion.INVALID_VERSION, this.data, this.incompatibleData, this.strings, this.extraString, this.extraInt, this.packageName);
    }
    
    private boolean shouldHaveData() {
        return this.headerKind == KotlinClassHeader.Kind.CLASS || this.headerKind == KotlinClassHeader.Kind.FILE_FACADE || this.headerKind == KotlinClassHeader.Kind.MULTIFILE_CLASS_PART;
    }
    
    @Nullable
    @Override
    public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(@NotNull final ClassId classId, @NotNull final SourceElement source) {
        if (classId == null) {
            $$$reportNull$$$0(0);
        }
        if (source == null) {
            $$$reportNull$$$0(1);
        }
        final FqName fqName = classId.asSingleFqName();
        if (fqName.equals(JvmAnnotationNames.METADATA_FQ_NAME)) {
            return new KotlinMetadataArgumentVisitor();
        }
        if (ReadKotlinClassHeaderAnnotationVisitor.IGNORE_OLD_METADATA) {
            return null;
        }
        if (this.headerKind != null) {
            return null;
        }
        final KotlinClassHeader.Kind newKind = ReadKotlinClassHeaderAnnotationVisitor.HEADER_KINDS.get(classId);
        if (newKind != null) {
            this.headerKind = newKind;
            return new OldDeprecatedAnnotationArgumentVisitor();
        }
        return null;
    }
    
    @Override
    public void visitEnd() {
    }
    
    static {
        IGNORE_OLD_METADATA = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
        (HEADER_KINDS = new HashMap<ClassId, KotlinClassHeader.Kind>()).put(ClassId.topLevel(new FqName("kotlin.jvm.internal.KotlinClass")), KotlinClassHeader.Kind.CLASS);
        ReadKotlinClassHeaderAnnotationVisitor.HEADER_KINDS.put(ClassId.topLevel(new FqName("kotlin.jvm.internal.KotlinFileFacade")), KotlinClassHeader.Kind.FILE_FACADE);
        ReadKotlinClassHeaderAnnotationVisitor.HEADER_KINDS.put(ClassId.topLevel(new FqName("kotlin.jvm.internal.KotlinMultifileClass")), KotlinClassHeader.Kind.MULTIFILE_CLASS);
        ReadKotlinClassHeaderAnnotationVisitor.HEADER_KINDS.put(ClassId.topLevel(new FqName("kotlin.jvm.internal.KotlinMultifileClassPart")), KotlinClassHeader.Kind.MULTIFILE_CLASS_PART);
        ReadKotlinClassHeaderAnnotationVisitor.HEADER_KINDS.put(ClassId.topLevel(new FqName("kotlin.jvm.internal.KotlinSyntheticClass")), KotlinClassHeader.Kind.SYNTHETIC_CLASS);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final String s = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        final Object[] array = new Object[3];
        switch (n) {
            default: {
                array[0] = "classId";
                break;
            }
            case 1: {
                array[0] = "source";
                break;
            }
        }
        array[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor";
        array[2] = "visitAnnotation";
        throw new IllegalArgumentException(String.format(s, array));
    }
    
    private class KotlinMetadataArgumentVisitor implements KotlinJvmBinaryClass.AnnotationArgumentVisitor
    {
        @Override
        public void visit(@Nullable final Name name, @Nullable final Object value) {
            if (name == null) {
                return;
            }
            final String string = name.asString();
            if ("k".equals(string)) {
                if (value instanceof Integer) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.headerKind = KotlinClassHeader.Kind.getById((int)value);
                }
            }
            else if ("mv".equals(string)) {
                if (value instanceof int[]) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.metadataVersionArray = (int[])value;
                }
            }
            else if ("bv".equals(string)) {
                if (value instanceof int[]) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.bytecodeVersion = new JvmBytecodeBinaryVersion((int[])value);
                }
            }
            else if ("xs".equals(string)) {
                if (value instanceof String) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.extraString = (String)value;
                }
            }
            else if ("xi".equals(string)) {
                if (value instanceof Integer) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.extraInt = (int)value;
                }
            }
            else if ("pn".equals(string) && value instanceof String) {
                ReadKotlinClassHeaderAnnotationVisitor.this.packageName = (String)value;
            }
        }
        
        @Override
        public void visitClassLiteral(@NotNull final Name name, @NotNull final ClassLiteralValue classLiteralValue) {
            if (name == null) {
                $$$reportNull$$$0(0);
            }
            if (classLiteralValue == null) {
                $$$reportNull$$$0(1);
            }
        }
        
        @Nullable
        @Override
        public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor visitArray(@NotNull final Name name) {
            if (name == null) {
                $$$reportNull$$$0(2);
            }
            final String string = name.asString();
            if ("d1".equals(string)) {
                return this.dataArrayVisitor();
            }
            if ("d2".equals(string)) {
                return this.stringsArrayVisitor();
            }
            return null;
        }
        
        @NotNull
        private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor dataArrayVisitor() {
            return new CollectStringArrayAnnotationVisitor() {
                @Override
                protected void visitEnd(@NotNull final String[] result) {
                    if (result == null) {
                        $$$reportNull$$$0(0);
                    }
                    ReadKotlinClassHeaderAnnotationVisitor.this.data = result;
                }
                
                private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1", "visitEnd"));
                }
            };
        }
        
        @NotNull
        private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor stringsArrayVisitor() {
            return new CollectStringArrayAnnotationVisitor() {
                @Override
                protected void visitEnd(@NotNull final String[] result) {
                    if (result == null) {
                        $$$reportNull$$$0(0);
                    }
                    ReadKotlinClassHeaderAnnotationVisitor.this.strings = result;
                }
                
                private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2", "visitEnd"));
                }
            };
        }
        
        @Override
        public void visitEnum(@NotNull final Name name, @NotNull final ClassId enumClassId, @NotNull final Name enumEntryName) {
            if (name == null) {
                $$$reportNull$$$0(3);
            }
            if (enumClassId == null) {
                $$$reportNull$$$0(4);
            }
            if (enumEntryName == null) {
                $$$reportNull$$$0(5);
            }
        }
        
        @Nullable
        @Override
        public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(@NotNull final Name name, @NotNull final ClassId classId) {
            if (name == null) {
                $$$reportNull$$$0(6);
            }
            if (classId == null) {
                $$$reportNull$$$0(7);
            }
            return null;
        }
        
        @Override
        public void visitEnd() {
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final String s = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            final Object[] array = new Object[3];
            switch (n) {
                default: {
                    array[0] = "name";
                    break;
                }
                case 1: {
                    array[0] = "classLiteralValue";
                    break;
                }
                case 4: {
                    array[0] = "enumClassId";
                    break;
                }
                case 5: {
                    array[0] = "enumEntryName";
                    break;
                }
                case 7: {
                    array[0] = "classId";
                    break;
                }
            }
            array[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor";
            switch (n) {
                default: {
                    array[2] = "visitClassLiteral";
                    break;
                }
                case 2: {
                    array[2] = "visitArray";
                    break;
                }
                case 3:
                case 4:
                case 5: {
                    array[2] = "visitEnum";
                    break;
                }
                case 6:
                case 7: {
                    array[2] = "visitAnnotation";
                    break;
                }
            }
            throw new IllegalArgumentException(String.format(s, array));
        }
    }
    
    private class OldDeprecatedAnnotationArgumentVisitor implements KotlinJvmBinaryClass.AnnotationArgumentVisitor
    {
        @Override
        public void visit(@Nullable final Name name, @Nullable final Object value) {
            if (name == null) {
                return;
            }
            final String string = name.asString();
            if ("version".equals(string)) {
                if (value instanceof int[]) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.metadataVersionArray = (int[])value;
                    if (ReadKotlinClassHeaderAnnotationVisitor.this.bytecodeVersion == null) {
                        ReadKotlinClassHeaderAnnotationVisitor.this.bytecodeVersion = new JvmBytecodeBinaryVersion((int[])value);
                    }
                }
            }
            else if ("multifileClassName".equals(string)) {
                ReadKotlinClassHeaderAnnotationVisitor.this.extraString = ((value instanceof String) ? ((String)value) : null);
            }
        }
        
        @Override
        public void visitClassLiteral(@NotNull final Name name, @NotNull final ClassLiteralValue classLiteralValue) {
            if (name == null) {
                $$$reportNull$$$0(0);
            }
            if (classLiteralValue == null) {
                $$$reportNull$$$0(1);
            }
        }
        
        @Nullable
        @Override
        public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor visitArray(@NotNull final Name name) {
            if (name == null) {
                $$$reportNull$$$0(2);
            }
            final String string = name.asString();
            if ("data".equals(string) || "filePartClassNames".equals(string)) {
                return this.dataArrayVisitor();
            }
            if ("strings".equals(string)) {
                return this.stringsArrayVisitor();
            }
            return null;
        }
        
        @NotNull
        private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor dataArrayVisitor() {
            return new CollectStringArrayAnnotationVisitor() {
                @Override
                protected void visitEnd(@NotNull final String[] data) {
                    if (data == null) {
                        $$$reportNull$$$0(0);
                    }
                    ReadKotlinClassHeaderAnnotationVisitor.this.data = data;
                }
                
                private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1", "visitEnd"));
                }
            };
        }
        
        @NotNull
        private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor stringsArrayVisitor() {
            return new CollectStringArrayAnnotationVisitor() {
                @Override
                protected void visitEnd(@NotNull final String[] data) {
                    if (data == null) {
                        $$$reportNull$$$0(0);
                    }
                    ReadKotlinClassHeaderAnnotationVisitor.this.strings = data;
                }
                
                private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2", "visitEnd"));
                }
            };
        }
        
        @Override
        public void visitEnum(@NotNull final Name name, @NotNull final ClassId enumClassId, @NotNull final Name enumEntryName) {
            if (name == null) {
                $$$reportNull$$$0(3);
            }
            if (enumClassId == null) {
                $$$reportNull$$$0(4);
            }
            if (enumEntryName == null) {
                $$$reportNull$$$0(5);
            }
        }
        
        @Nullable
        @Override
        public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(@NotNull final Name name, @NotNull final ClassId classId) {
            if (name == null) {
                $$$reportNull$$$0(6);
            }
            if (classId == null) {
                $$$reportNull$$$0(7);
            }
            return null;
        }
        
        @Override
        public void visitEnd() {
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final String s = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            final Object[] array = new Object[3];
            switch (n) {
                default: {
                    array[0] = "name";
                    break;
                }
                case 1: {
                    array[0] = "classLiteralValue";
                    break;
                }
                case 4: {
                    array[0] = "enumClassId";
                    break;
                }
                case 5: {
                    array[0] = "enumEntryName";
                    break;
                }
                case 7: {
                    array[0] = "classId";
                    break;
                }
            }
            array[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor";
            switch (n) {
                default: {
                    array[2] = "visitClassLiteral";
                    break;
                }
                case 2: {
                    array[2] = "visitArray";
                    break;
                }
                case 3:
                case 4:
                case 5: {
                    array[2] = "visitEnum";
                    break;
                }
                case 6:
                case 7: {
                    array[2] = "visitAnnotation";
                    break;
                }
            }
            throw new IllegalArgumentException(String.format(s, array));
        }
    }
    
    private abstract static class CollectStringArrayAnnotationVisitor implements KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
    {
        private final List<String> strings;
        
        public CollectStringArrayAnnotationVisitor() {
            this.strings = new ArrayList<String>();
        }
        
        @Override
        public void visit(@Nullable final Object value) {
            if (value instanceof String) {
                this.strings.add((String)value);
            }
        }
        
        @Override
        public void visitEnum(@NotNull final ClassId enumClassId, @NotNull final Name enumEntryName) {
            if (enumClassId == null) {
                $$$reportNull$$$0(0);
            }
            if (enumEntryName == null) {
                $$$reportNull$$$0(1);
            }
        }
        
        @Override
        public void visitClassLiteral(@NotNull final ClassLiteralValue classLiteralValue) {
            if (classLiteralValue == null) {
                $$$reportNull$$$0(2);
            }
        }
        
        @Override
        public void visitEnd() {
            this.visitEnd(this.strings.toArray(new String[0]));
        }
        
        protected abstract void visitEnd(@NotNull final String[] p0);
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final String s = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            final Object[] array = new Object[3];
            switch (n) {
                default: {
                    array[0] = "enumClassId";
                    break;
                }
                case 1: {
                    array[0] = "enumEntryName";
                    break;
                }
                case 2: {
                    array[0] = "classLiteralValue";
                    break;
                }
            }
            array[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$CollectStringArrayAnnotationVisitor";
            switch (n) {
                default: {
                    array[2] = "visitEnum";
                    break;
                }
                case 2: {
                    array[2] = "visitClassLiteral";
                    break;
                }
            }
            throw new IllegalArgumentException(String.format(s, array));
        }
    }
}
