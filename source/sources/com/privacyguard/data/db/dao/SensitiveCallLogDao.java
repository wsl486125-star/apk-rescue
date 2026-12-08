package com.privacyguard.data.db.dao;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.privacyguard.data.model.SensitiveCallLog;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: SensitiveCallLogDao.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\bH'J$\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH'J\u000e\u0010\u000e\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/privacyguard/data/db/dao/SensitiveCallLogDao;", "", "insert", "", "log", "Lcom/privacyguard/data/model/SensitiveCallLog;", "(Lcom/privacyguard/data/model/SensitiveCallLog;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAll", "Lkotlinx/coroutines/flow/Flow;", "", "getByTimeRange", "startTime", "", "endTime", "deleteAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes8.dex */
public interface SensitiveCallLogDao {
    Object deleteAll(Continuation<? super Unit> continuation);

    Flow<List<SensitiveCallLog>> getAll();

    Flow<List<SensitiveCallLog>> getByTimeRange(long startTime, long endTime);

    Object insert(SensitiveCallLog sensitiveCallLog, Continuation<? super Unit> continuation);
}
