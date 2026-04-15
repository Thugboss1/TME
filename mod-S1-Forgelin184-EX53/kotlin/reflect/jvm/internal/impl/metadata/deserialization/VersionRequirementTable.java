// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import java.util.List;

public final class VersionRequirementTable
{
    private final List<ProtoBuf.VersionRequirement> infos;
    @NotNull
    private static final VersionRequirementTable EMPTY;
    public static final Companion Companion;
    
    @Nullable
    public final ProtoBuf.VersionRequirement get(final int id) {
        return CollectionsKt___CollectionsKt.getOrNull((List<? extends ProtoBuf.VersionRequirement>)this.infos, id);
    }
    
    private VersionRequirementTable(final List<ProtoBuf.VersionRequirement> infos) {
        this.infos = infos;
    }
    
    static {
        Companion = new Companion(null);
        EMPTY = new VersionRequirementTable(CollectionsKt__CollectionsKt.emptyList());
    }
    
    public static final /* synthetic */ VersionRequirementTable access$getEMPTY$cp() {
        return VersionRequirementTable.EMPTY;
    }
    
    public static final class Companion
    {
        @NotNull
        public final VersionRequirementTable getEMPTY() {
            return VersionRequirementTable.access$getEMPTY$cp();
        }
        
        @NotNull
        public final VersionRequirementTable create(@NotNull final ProtoBuf.VersionRequirementTable table) {
            Intrinsics.checkParameterIsNotNull(table, "table");
            VersionRequirementTable empty;
            if (table.getRequirementCount() == 0) {
                empty = this.getEMPTY();
            }
            else {
                final List<ProtoBuf.VersionRequirement> requirementList;
                empty = new VersionRequirementTable(requirementList, null);
                requirementList = table.getRequirementList();
                Intrinsics.checkExpressionValueIsNotNull(requirementList, "table.requirementList");
            }
            return empty;
        }
        
        private Companion() {
        }
    }
}
