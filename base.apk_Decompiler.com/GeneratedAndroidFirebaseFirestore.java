package io.flutter.plugins.firebase.firestore;

import android.util.Log;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GeneratedAndroidFirebaseFirestore {

    public static final class AggregateQuery {
        private String field;
        private AggregateType type;

        public static final class Builder {
            private String field;
            private AggregateType type;

            public AggregateQuery build() {
                AggregateQuery aggregateQuery = new AggregateQuery();
                aggregateQuery.setType(this.type);
                aggregateQuery.setField(this.field);
                return aggregateQuery;
            }

            public Builder setField(String str) {
                this.field = str;
                return this;
            }

            public Builder setType(AggregateType aggregateType) {
                this.type = aggregateType;
                return this;
            }
        }

        public static AggregateQuery fromList(ArrayList<Object> arrayList) {
            AggregateQuery aggregateQuery = new AggregateQuery();
            aggregateQuery.setType(AggregateType.values()[((Integer) arrayList.get(0)).intValue()]);
            aggregateQuery.setField((String) arrayList.get(1));
            return aggregateQuery;
        }

        public String getField() {
            return this.field;
        }

        public AggregateType getType() {
            return this.type;
        }

        public void setField(String str) {
            this.field = str;
        }

        public void setType(AggregateType aggregateType) {
            if (aggregateType != null) {
                this.type = aggregateType;
                return;
            }
            throw new IllegalStateException("Nonnull field \"type\" is null.");
        }

        public ArrayList<Object> toList() {
            Integer num;
            ArrayList<Object> arrayList = new ArrayList<>(2);
            AggregateType aggregateType = this.type;
            if (aggregateType == null) {
                num = null;
            } else {
                num = Integer.valueOf(aggregateType.index);
            }
            arrayList.add(num);
            arrayList.add(this.field);
            return arrayList;
        }
    }

    public static final class AggregateQueryResponse {
        private String field;
        private AggregateType type;
        private Double value;

        public static final class Builder {
            private String field;
            private AggregateType type;
            private Double value;

            public AggregateQueryResponse build() {
                AggregateQueryResponse aggregateQueryResponse = new AggregateQueryResponse();
                aggregateQueryResponse.setType(this.type);
                aggregateQueryResponse.setField(this.field);
                aggregateQueryResponse.setValue(this.value);
                return aggregateQueryResponse;
            }

            public Builder setField(String str) {
                this.field = str;
                return this;
            }

            public Builder setType(AggregateType aggregateType) {
                this.type = aggregateType;
                return this;
            }

            public Builder setValue(Double d6) {
                this.value = d6;
                return this;
            }
        }

        public static AggregateQueryResponse fromList(ArrayList<Object> arrayList) {
            AggregateQueryResponse aggregateQueryResponse = new AggregateQueryResponse();
            aggregateQueryResponse.setType(AggregateType.values()[((Integer) arrayList.get(0)).intValue()]);
            aggregateQueryResponse.setField((String) arrayList.get(1));
            aggregateQueryResponse.setValue((Double) arrayList.get(2));
            return aggregateQueryResponse;
        }

        public String getField() {
            return this.field;
        }

        public AggregateType getType() {
            return this.type;
        }

        public Double getValue() {
            return this.value;
        }

        public void setField(String str) {
            this.field = str;
        }

        public void setType(AggregateType aggregateType) {
            if (aggregateType != null) {
                this.type = aggregateType;
                return;
            }
            throw new IllegalStateException("Nonnull field \"type\" is null.");
        }

        public void setValue(Double d6) {
            this.value = d6;
        }

        public ArrayList<Object> toList() {
            Integer num;
            ArrayList<Object> arrayList = new ArrayList<>(3);
            AggregateType aggregateType = this.type;
            if (aggregateType == null) {
                num = null;
            } else {
                num = Integer.valueOf(aggregateType.index);
            }
            arrayList.add(num);
            arrayList.add(this.field);
            arrayList.add(this.value);
            return arrayList;
        }
    }

    public enum AggregateSource {
        SERVER(0);
        
        final int index;

        private AggregateSource(int i6) {
            this.index = i6;
        }
    }

    public enum AggregateType {
        COUNT(0),
        SUM(1),
        AVERAGE(2);
        
        final int index;

        private AggregateType(int i6) {
            this.index = i6;
        }
    }

    public enum DocumentChangeType {
        ADDED(0),
        MODIFIED(1),
        REMOVED(2);
        
        final int index;

        private DocumentChangeType(int i6) {
            this.index = i6;
        }
    }

    public static final class DocumentReferenceRequest {
        private Map<Object, Object> data;
        private PigeonDocumentOption option;
        private String path;
        private ServerTimestampBehavior serverTimestampBehavior;
        private Source source;

        public static final class Builder {
            private Map<Object, Object> data;
            private PigeonDocumentOption option;
            private String path;
            private ServerTimestampBehavior serverTimestampBehavior;
            private Source source;

            public DocumentReferenceRequest build() {
                DocumentReferenceRequest documentReferenceRequest = new DocumentReferenceRequest();
                documentReferenceRequest.setPath(this.path);
                documentReferenceRequest.setData(this.data);
                documentReferenceRequest.setOption(this.option);
                documentReferenceRequest.setSource(this.source);
                documentReferenceRequest.setServerTimestampBehavior(this.serverTimestampBehavior);
                return documentReferenceRequest;
            }

            public Builder setData(Map<Object, Object> map) {
                this.data = map;
                return this;
            }

            public Builder setOption(PigeonDocumentOption pigeonDocumentOption) {
                this.option = pigeonDocumentOption;
                return this;
            }

            public Builder setPath(String str) {
                this.path = str;
                return this;
            }

            public Builder setServerTimestampBehavior(ServerTimestampBehavior serverTimestampBehavior2) {
                this.serverTimestampBehavior = serverTimestampBehavior2;
                return this;
            }

            public Builder setSource(Source source2) {
                this.source = source2;
                return this;
            }
        }

        public static DocumentReferenceRequest fromList(ArrayList<Object> arrayList) {
            PigeonDocumentOption pigeonDocumentOption;
            Source source2;
            DocumentReferenceRequest documentReferenceRequest = new DocumentReferenceRequest();
            documentReferenceRequest.setPath((String) arrayList.get(0));
            documentReferenceRequest.setData((Map) arrayList.get(1));
            Object obj = arrayList.get(2);
            ServerTimestampBehavior serverTimestampBehavior2 = null;
            if (obj == null) {
                pigeonDocumentOption = null;
            } else {
                pigeonDocumentOption = PigeonDocumentOption.fromList((ArrayList) obj);
            }
            documentReferenceRequest.setOption(pigeonDocumentOption);
            Object obj2 = arrayList.get(3);
            if (obj2 == null) {
                source2 = null;
            } else {
                source2 = Source.values()[((Integer) obj2).intValue()];
            }
            documentReferenceRequest.setSource(source2);
            Object obj3 = arrayList.get(4);
            if (obj3 != null) {
                serverTimestampBehavior2 = ServerTimestampBehavior.values()[((Integer) obj3).intValue()];
            }
            documentReferenceRequest.setServerTimestampBehavior(serverTimestampBehavior2);
            return documentReferenceRequest;
        }

        public Map<Object, Object> getData() {
            return this.data;
        }

        public PigeonDocumentOption getOption() {
            return this.option;
        }

        public String getPath() {
            return this.path;
        }

        public ServerTimestampBehavior getServerTimestampBehavior() {
            return this.serverTimestampBehavior;
        }

        public Source getSource() {
            return this.source;
        }

        public void setData(Map<Object, Object> map) {
            this.data = map;
        }

        public void setOption(PigeonDocumentOption pigeonDocumentOption) {
            this.option = pigeonDocumentOption;
        }

        public void setPath(String str) {
            if (str != null) {
                this.path = str;
                return;
            }
            throw new IllegalStateException("Nonnull field \"path\" is null.");
        }

        public void setServerTimestampBehavior(ServerTimestampBehavior serverTimestampBehavior2) {
            this.serverTimestampBehavior = serverTimestampBehavior2;
        }

        public void setSource(Source source2) {
            this.source = source2;
        }

        public ArrayList<Object> toList() {
            ArrayList<Object> arrayList;
            Integer num;
            ArrayList<Object> arrayList2 = new ArrayList<>(5);
            arrayList2.add(this.path);
            arrayList2.add(this.data);
            PigeonDocumentOption pigeonDocumentOption = this.option;
            Integer num2 = null;
            if (pigeonDocumentOption == null) {
                arrayList = null;
            } else {
                arrayList = pigeonDocumentOption.toList();
            }
            arrayList2.add(arrayList);
            Source source2 = this.source;
            if (source2 == null) {
                num = null;
            } else {
                num = Integer.valueOf(source2.index);
            }
            arrayList2.add(num);
            ServerTimestampBehavior serverTimestampBehavior2 = this.serverTimestampBehavior;
            if (serverTimestampBehavior2 != null) {
                num2 = Integer.valueOf(serverTimestampBehavior2.index);
            }
            arrayList2.add(num2);
            return arrayList2;
        }
    }

    public interface FirebaseFirestoreHostApi {
        static MessageCodec<Object> getCodec() {
            return FirebaseFirestoreHostApiCodec.INSTANCE;
        }

        /* access modifiers changed from: private */
        static /* synthetic */ void lambda$setup$0(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.loadBundle((FirestorePigeonFirebaseApp) arrayList2.get(0), (byte[]) arrayList2.get(1), new Result<String>() {
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                public void success(String str) {
                    arrayList.add(0, str);
                    reply.reply(arrayList);
                }
            });
        }

        /* access modifiers changed from: private */
        static /* synthetic */ void lambda$setup$1(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.namedQueryGet((FirestorePigeonFirebaseApp) arrayList2.get(0), (String) arrayList2.get(1), (PigeonGetOptions) arrayList2.get(2), new Result<PigeonQuerySnapshot>() {
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                public void success(PigeonQuerySnapshot pigeonQuerySnapshot) {
                    arrayList.add(0, pigeonQuerySnapshot);
                    reply.reply(arrayList);
                }
            });
        }

        /* access modifiers changed from: private */
        static /* synthetic */ void lambda$setup$10(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            Long l5;
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            FirestorePigeonFirebaseApp firestorePigeonFirebaseApp = (FirestorePigeonFirebaseApp) arrayList2.get(0);
            Number number = (Number) arrayList2.get(1);
            Number number2 = (Number) arrayList2.get(2);
            AnonymousClass11 r32 = new Result<String>() {
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                public void success(String str) {
                    arrayList.add(0, str);
                    reply.reply(arrayList);
                }
            };
            Long l6 = null;
            if (number == null) {
                l5 = null;
            } else {
                l5 = Long.valueOf(number.longValue());
            }
            if (number2 != null) {
                l6 = Long.valueOf(number2.longValue());
            }
            firebaseFirestoreHostApi.transactionCreate(firestorePigeonFirebaseApp, l5, l6, r32);
        }

        /* access modifiers changed from: private */
        static /* synthetic */ void lambda$setup$11(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.transactionStoreResult((String) arrayList2.get(0), PigeonTransactionResult.values()[((Integer) arrayList2.get(1)).intValue()], (List) arrayList2.get(2), new Result<Void>() {
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                public void success(Void voidR) {
                    arrayList.add(0, (Object) null);
                    reply.reply(arrayList);
                }
            });
        }

        /* access modifiers changed from: private */
        static /* synthetic */ void lambda$setup$12(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.transactionGet((FirestorePigeonFirebaseApp) arrayList2.get(0), (String) arrayList2.get(1), (String) arrayList2.get(2), new Result<PigeonDocumentSnapshot>() {
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                public void success(PigeonDocumentSnapshot pigeonDocumentSnapshot) {
                    arrayList.add(0, pigeonDocumentSnapshot);
                    reply.reply(arrayList);
                }
            });
        }

        /* access modifiers changed from: private */
        static /* synthetic */ void lambda$setup$13(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.documentReferenceSet((FirestorePigeonFirebaseApp) arrayList2.get(0), (DocumentReferenceRequest) arrayList2.get(1), new Result<Void>() {
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                public void success(Void voidR) {
                    arrayList.add(0, (Object) null);
                    reply.reply(arrayList);
                }
            });
        }

        /* access modifiers changed from: private */
        static /* synthetic */ void lambda$setup$14(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.documentReferenceUpdate((FirestorePigeonFirebaseApp) arrayList2.get(0), (DocumentReferenceRequest) arrayList2.get(1), new Result<Void>() {
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                public void success(Void voidR) {
                    arrayList.add(0, (Object) null);
                    reply.reply(arrayList);
                }
            });
        }

        /* access modifiers changed from: private */
        static /* synthetic */ void lambda$setup$15(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.documentReferenceGet((FirestorePigeonFirebaseApp) arrayList2.get(0), (DocumentReferenceRequest) arrayList2.get(1), new Result<PigeonDocumentSnapshot>() {
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                public void success(PigeonDocumentSnapshot pigeonDocumentSnapshot) {
                    arrayList.add(0, pigeonDocumentSnapshot);
                    reply.reply(arrayList);
                }
            });
        }

        /* access modifiers changed from: private */
        static /* synthetic */ void lambda$setup$16(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.documentReferenceDelete((FirestorePigeonFirebaseApp) arrayList2.get(0), (DocumentReferenceRequest) arrayList2.get(1), new Result<Void>() {
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                public void success(Void voidR) {
                    arrayList.add(0, (Object) null);
                    reply.reply(arrayList);
                }
            });
        }

        /* access modifiers changed from: private */
        static /* synthetic */ void lambda$setup$17(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.queryGet((FirestorePigeonFirebaseApp) arrayList2.get(0), (String) arrayList2.get(1), (Boolean) arrayList2.get(2), (PigeonQueryParameters) arrayList2.get(3), (PigeonGetOptions) arrayList2.get(4), new Result<PigeonQuerySnapshot>() {
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                public void success(PigeonQuerySnapshot pigeonQuerySnapshot) {
                    arrayList.add(0, pigeonQuerySnapshot);
                    reply.reply(arrayList);
                }
            });
        }

        /* access modifiers changed from: private */
        static /* synthetic */ void lambda$setup$18(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.aggregateQuery((FirestorePigeonFirebaseApp) arrayList2.get(0), (String) arrayList2.get(1), (PigeonQueryParameters) arrayList2.get(2), AggregateSource.values()[((Integer) arrayList2.get(3)).intValue()], (List) arrayList2.get(4), (Boolean) arrayList2.get(5), new Result<List<AggregateQueryResponse>>() {
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                public void success(List<AggregateQueryResponse> list) {
                    arrayList.add(0, list);
                    reply.reply(arrayList);
                }
            });
        }

        /* access modifiers changed from: private */
        static /* synthetic */ void lambda$setup$19(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.writeBatchCommit((FirestorePigeonFirebaseApp) arrayList2.get(0), (List) arrayList2.get(1), new Result<Void>() {
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                public void success(Void voidR) {
                    arrayList.add(0, (Object) null);
                    reply.reply(arrayList);
                }
            });
        }

        /* access modifiers changed from: private */
        static /* synthetic */ void lambda$setup$2(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            firebaseFirestoreHostApi.clearPersistence((FirestorePigeonFirebaseApp) ((ArrayList) obj).get(0), new Result<Void>() {
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                public void success(Void voidR) {
                    arrayList.add(0, (Object) null);
                    reply.reply(arrayList);
                }
            });
        }

        /* access modifiers changed from: private */
        static /* synthetic */ void lambda$setup$20(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.querySnapshot((FirestorePigeonFirebaseApp) arrayList2.get(0), (String) arrayList2.get(1), (Boolean) arrayList2.get(2), (PigeonQueryParameters) arrayList2.get(3), (PigeonGetOptions) arrayList2.get(4), (Boolean) arrayList2.get(5), ListenSource.values()[((Integer) arrayList2.get(6)).intValue()], new Result<String>() {
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                public void success(String str) {
                    arrayList.add(0, str);
                    reply.reply(arrayList);
                }
            });
        }

        /* access modifiers changed from: private */
        static /* synthetic */ void lambda$setup$21(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.documentReferenceSnapshot((FirestorePigeonFirebaseApp) arrayList2.get(0), (DocumentReferenceRequest) arrayList2.get(1), (Boolean) arrayList2.get(2), ListenSource.values()[((Integer) arrayList2.get(3)).intValue()], new Result<String>() {
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                public void success(String str) {
                    arrayList.add(0, str);
                    reply.reply(arrayList);
                }
            });
        }

        /* access modifiers changed from: private */
        static /* synthetic */ void lambda$setup$22(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.persistenceCacheIndexManagerRequest((FirestorePigeonFirebaseApp) arrayList2.get(0), PersistenceCacheIndexManagerRequest.values()[((Integer) arrayList2.get(1)).intValue()], new Result<Void>() {
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                public void success(Void voidR) {
                    arrayList.add(0, (Object) null);
                    reply.reply(arrayList);
                }
            });
        }

        /* access modifiers changed from: private */
        static /* synthetic */ void lambda$setup$3(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            firebaseFirestoreHostApi.disableNetwork((FirestorePigeonFirebaseApp) ((ArrayList) obj).get(0), new Result<Void>() {
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                public void success(Void voidR) {
                    arrayList.add(0, (Object) null);
                    reply.reply(arrayList);
                }
            });
        }

        /* access modifiers changed from: private */
        static /* synthetic */ void lambda$setup$4(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            firebaseFirestoreHostApi.enableNetwork((FirestorePigeonFirebaseApp) ((ArrayList) obj).get(0), new Result<Void>() {
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                public void success(Void voidR) {
                    arrayList.add(0, (Object) null);
                    reply.reply(arrayList);
                }
            });
        }

        /* access modifiers changed from: private */
        static /* synthetic */ void lambda$setup$5(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            firebaseFirestoreHostApi.terminate((FirestorePigeonFirebaseApp) ((ArrayList) obj).get(0), new Result<Void>() {
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                public void success(Void voidR) {
                    arrayList.add(0, (Object) null);
                    reply.reply(arrayList);
                }
            });
        }

        /* access modifiers changed from: private */
        static /* synthetic */ void lambda$setup$6(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            firebaseFirestoreHostApi.waitForPendingWrites((FirestorePigeonFirebaseApp) ((ArrayList) obj).get(0), new Result<Void>() {
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                public void success(Void voidR) {
                    arrayList.add(0, (Object) null);
                    reply.reply(arrayList);
                }
            });
        }

        /* access modifiers changed from: private */
        static /* synthetic */ void lambda$setup$7(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.setIndexConfiguration((FirestorePigeonFirebaseApp) arrayList2.get(0), (String) arrayList2.get(1), new Result<Void>() {
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                public void success(Void voidR) {
                    arrayList.add(0, (Object) null);
                    reply.reply(arrayList);
                }
            });
        }

        /* access modifiers changed from: private */
        static /* synthetic */ void lambda$setup$8(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            firebaseFirestoreHostApi.setLoggingEnabled((Boolean) ((ArrayList) obj).get(0), new Result<Void>() {
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                public void success(Void voidR) {
                    arrayList.add(0, (Object) null);
                    reply.reply(arrayList);
                }
            });
        }

        /* access modifiers changed from: private */
        static /* synthetic */ void lambda$setup$9(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            firebaseFirestoreHostApi.snapshotsInSyncSetup((FirestorePigeonFirebaseApp) ((ArrayList) obj).get(0), new Result<String>() {
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                public void success(String str) {
                    arrayList.add(0, str);
                    reply.reply(arrayList);
                }
            });
        }

        static void setup(BinaryMessenger binaryMessenger, FirebaseFirestoreHostApi firebaseFirestoreHostApi) {
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.loadBundle", getCodec());
            if (firebaseFirestoreHostApi != null) {
                basicMessageChannel.setMessageHandler(new d(firebaseFirestoreHostApi, 0));
            } else {
                basicMessageChannel.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.namedQueryGet", getCodec());
            if (firebaseFirestoreHostApi != null) {
                basicMessageChannel2.setMessageHandler(new d(firebaseFirestoreHostApi, 2));
            } else {
                basicMessageChannel2.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.clearPersistence", getCodec());
            if (firebaseFirestoreHostApi != null) {
                basicMessageChannel3.setMessageHandler(new d(firebaseFirestoreHostApi, 6));
            } else {
                basicMessageChannel3.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.disableNetwork", getCodec());
            if (firebaseFirestoreHostApi != null) {
                basicMessageChannel4.setMessageHandler(new d(firebaseFirestoreHostApi, 7));
            } else {
                basicMessageChannel4.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.enableNetwork", getCodec());
            if (firebaseFirestoreHostApi != null) {
                basicMessageChannel5.setMessageHandler(new d(firebaseFirestoreHostApi, 8));
            } else {
                basicMessageChannel5.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.terminate", getCodec());
            if (firebaseFirestoreHostApi != null) {
                basicMessageChannel6.setMessageHandler(new d(firebaseFirestoreHostApi, 9));
            } else {
                basicMessageChannel6.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.waitForPendingWrites", getCodec());
            if (firebaseFirestoreHostApi != null) {
                basicMessageChannel7.setMessageHandler(new d(firebaseFirestoreHostApi, 10));
            } else {
                basicMessageChannel7.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.setIndexConfiguration", getCodec());
            if (firebaseFirestoreHostApi != null) {
                basicMessageChannel8.setMessageHandler(new d(firebaseFirestoreHostApi, 12));
            } else {
                basicMessageChannel8.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.setLoggingEnabled", getCodec());
            if (firebaseFirestoreHostApi != null) {
                basicMessageChannel9.setMessageHandler(new d(firebaseFirestoreHostApi, 13));
            } else {
                basicMessageChannel9.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel10 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.snapshotsInSyncSetup", getCodec());
            if (firebaseFirestoreHostApi != null) {
                basicMessageChannel10.setMessageHandler(new d(firebaseFirestoreHostApi, 14));
            } else {
                basicMessageChannel10.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel11 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.transactionCreate", getCodec());
            if (firebaseFirestoreHostApi != null) {
                basicMessageChannel11.setMessageHandler(new d(firebaseFirestoreHostApi, 11));
            } else {
                basicMessageChannel11.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel12 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.transactionStoreResult", getCodec());
            if (firebaseFirestoreHostApi != null) {
                basicMessageChannel12.setMessageHandler(new d(firebaseFirestoreHostApi, 15));
            } else {
                basicMessageChannel12.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel13 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.transactionGet", getCodec());
            if (firebaseFirestoreHostApi != null) {
                basicMessageChannel13.setMessageHandler(new d(firebaseFirestoreHostApi, 16));
            } else {
                basicMessageChannel13.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel14 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.documentReferenceSet", getCodec());
            if (firebaseFirestoreHostApi != null) {
                basicMessageChannel14.setMessageHandler(new d(firebaseFirestoreHostApi, 17));
            } else {
                basicMessageChannel14.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel15 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.documentReferenceUpdate", getCodec());
            if (firebaseFirestoreHostApi != null) {
                basicMessageChannel15.setMessageHandler(new d(firebaseFirestoreHostApi, 18));
            } else {
                basicMessageChannel15.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel16 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.documentReferenceGet", getCodec());
            if (firebaseFirestoreHostApi != null) {
                basicMessageChannel16.setMessageHandler(new d(firebaseFirestoreHostApi, 19));
            } else {
                basicMessageChannel16.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel17 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.documentReferenceDelete", getCodec());
            if (firebaseFirestoreHostApi != null) {
                basicMessageChannel17.setMessageHandler(new d(firebaseFirestoreHostApi, 20));
            } else {
                basicMessageChannel17.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel18 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.queryGet", getCodec());
            if (firebaseFirestoreHostApi != null) {
                basicMessageChannel18.setMessageHandler(new d(firebaseFirestoreHostApi, 21));
            } else {
                basicMessageChannel18.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel19 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.aggregateQuery", getCodec());
            if (firebaseFirestoreHostApi != null) {
                basicMessageChannel19.setMessageHandler(new d(firebaseFirestoreHostApi, 22));
            } else {
                basicMessageChannel19.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel20 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.writeBatchCommit", getCodec());
            if (firebaseFirestoreHostApi != null) {
                basicMessageChannel20.setMessageHandler(new d(firebaseFirestoreHostApi, 1));
            } else {
                basicMessageChannel20.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel21 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.querySnapshot", getCodec());
            if (firebaseFirestoreHostApi != null) {
                basicMessageChannel21.setMessageHandler(new d(firebaseFirestoreHostApi, 3));
            } else {
                basicMessageChannel21.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel22 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.documentReferenceSnapshot", getCodec());
            if (firebaseFirestoreHostApi != null) {
                basicMessageChannel22.setMessageHandler(new d(firebaseFirestoreHostApi, 4));
            } else {
                basicMessageChannel22.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel23 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.persistenceCacheIndexManagerRequest", getCodec());
            if (firebaseFirestoreHostApi != null) {
                basicMessageChannel23.setMessageHandler(new d(firebaseFirestoreHostApi, 5));
            } else {
                basicMessageChannel23.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
        }

        void aggregateQuery(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, PigeonQueryParameters pigeonQueryParameters, AggregateSource aggregateSource, List<AggregateQuery> list, Boolean bool, Result<List<AggregateQueryResponse>> result);

        void clearPersistence(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, Result<Void> result);

        void disableNetwork(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, Result<Void> result);

        void documentReferenceDelete(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, DocumentReferenceRequest documentReferenceRequest, Result<Void> result);

        void documentReferenceGet(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, DocumentReferenceRequest documentReferenceRequest, Result<PigeonDocumentSnapshot> result);

        void documentReferenceSet(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, DocumentReferenceRequest documentReferenceRequest, Result<Void> result);

        void documentReferenceSnapshot(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, DocumentReferenceRequest documentReferenceRequest, Boolean bool, ListenSource listenSource, Result<String> result);

        void documentReferenceUpdate(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, DocumentReferenceRequest documentReferenceRequest, Result<Void> result);

        void enableNetwork(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, Result<Void> result);

        void loadBundle(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, byte[] bArr, Result<String> result);

        void namedQueryGet(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, PigeonGetOptions pigeonGetOptions, Result<PigeonQuerySnapshot> result);

        void persistenceCacheIndexManagerRequest(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, PersistenceCacheIndexManagerRequest persistenceCacheIndexManagerRequest, Result<Void> result);

        void queryGet(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, Boolean bool, PigeonQueryParameters pigeonQueryParameters, PigeonGetOptions pigeonGetOptions, Result<PigeonQuerySnapshot> result);

        void querySnapshot(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, Boolean bool, PigeonQueryParameters pigeonQueryParameters, PigeonGetOptions pigeonGetOptions, Boolean bool2, ListenSource listenSource, Result<String> result);

        void setIndexConfiguration(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, Result<Void> result);

        void setLoggingEnabled(Boolean bool, Result<Void> result);

        void snapshotsInSyncSetup(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, Result<String> result);

        void terminate(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, Result<Void> result);

        void transactionCreate(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, Long l5, Long l6, Result<String> result);

        void transactionGet(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, String str2, Result<PigeonDocumentSnapshot> result);

        void transactionStoreResult(String str, PigeonTransactionResult pigeonTransactionResult, List<PigeonTransactionCommand> list, Result<Void> result);

        void waitForPendingWrites(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, Result<Void> result);

        void writeBatchCommit(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, List<PigeonTransactionCommand> list, Result<Void> result);
    }

    public static class FirebaseFirestoreHostApiCodec extends FlutterFirebaseFirestoreMessageCodec {
        public static final FirebaseFirestoreHostApiCodec INSTANCE = new FirebaseFirestoreHostApiCodec();

        private FirebaseFirestoreHostApiCodec() {
        }

        public Object readValueOfType(byte b6, ByteBuffer byteBuffer) {
            switch (b6) {
                case Byte.MIN_VALUE:
                    return AggregateQuery.fromList((ArrayList) readValue(byteBuffer));
                case -127:
                    return AggregateQueryResponse.fromList((ArrayList) readValue(byteBuffer));
                case -126:
                    return DocumentReferenceRequest.fromList((ArrayList) readValue(byteBuffer));
                case -125:
                    return FirestorePigeonFirebaseApp.fromList((ArrayList) readValue(byteBuffer));
                case -124:
                    return PigeonDocumentChange.fromList((ArrayList) readValue(byteBuffer));
                case -123:
                    return PigeonDocumentOption.fromList((ArrayList) readValue(byteBuffer));
                case -122:
                    return PigeonDocumentSnapshot.fromList((ArrayList) readValue(byteBuffer));
                case -121:
                    return PigeonFirebaseSettings.fromList((ArrayList) readValue(byteBuffer));
                case -120:
                    return PigeonGetOptions.fromList((ArrayList) readValue(byteBuffer));
                case -119:
                    return PigeonQueryParameters.fromList((ArrayList) readValue(byteBuffer));
                case -118:
                    return PigeonQuerySnapshot.fromList((ArrayList) readValue(byteBuffer));
                case -117:
                    return PigeonSnapshotMetadata.fromList((ArrayList) readValue(byteBuffer));
                case -116:
                    return PigeonTransactionCommand.fromList((ArrayList) readValue(byteBuffer));
                default:
                    return super.readValueOfType(b6, byteBuffer);
            }
        }

        public void writeValue(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
            if (obj instanceof AggregateQuery) {
                byteArrayOutputStream.write(128);
                writeValue(byteArrayOutputStream, ((AggregateQuery) obj).toList());
            } else if (obj instanceof AggregateQueryResponse) {
                byteArrayOutputStream.write(129);
                writeValue(byteArrayOutputStream, ((AggregateQueryResponse) obj).toList());
            } else if (obj instanceof DocumentReferenceRequest) {
                byteArrayOutputStream.write(130);
                writeValue(byteArrayOutputStream, ((DocumentReferenceRequest) obj).toList());
            } else if (obj instanceof FirestorePigeonFirebaseApp) {
                byteArrayOutputStream.write(131);
                writeValue(byteArrayOutputStream, ((FirestorePigeonFirebaseApp) obj).toList());
            } else if (obj instanceof PigeonDocumentChange) {
                byteArrayOutputStream.write(132);
                writeValue(byteArrayOutputStream, ((PigeonDocumentChange) obj).toList());
            } else if (obj instanceof PigeonDocumentOption) {
                byteArrayOutputStream.write(133);
                writeValue(byteArrayOutputStream, ((PigeonDocumentOption) obj).toList());
            } else if (obj instanceof PigeonDocumentSnapshot) {
                byteArrayOutputStream.write(134);
                writeValue(byteArrayOutputStream, ((PigeonDocumentSnapshot) obj).toList());
            } else if (obj instanceof PigeonFirebaseSettings) {
                byteArrayOutputStream.write(135);
                writeValue(byteArrayOutputStream, ((PigeonFirebaseSettings) obj).toList());
            } else if (obj instanceof PigeonGetOptions) {
                byteArrayOutputStream.write(136);
                writeValue(byteArrayOutputStream, ((PigeonGetOptions) obj).toList());
            } else if (obj instanceof PigeonQueryParameters) {
                byteArrayOutputStream.write(137);
                writeValue(byteArrayOutputStream, ((PigeonQueryParameters) obj).toList());
            } else if (obj instanceof PigeonQuerySnapshot) {
                byteArrayOutputStream.write(138);
                writeValue(byteArrayOutputStream, ((PigeonQuerySnapshot) obj).toList());
            } else if (obj instanceof PigeonSnapshotMetadata) {
                byteArrayOutputStream.write(139);
                writeValue(byteArrayOutputStream, ((PigeonSnapshotMetadata) obj).toList());
            } else if (obj instanceof PigeonTransactionCommand) {
                byteArrayOutputStream.write(140);
                writeValue(byteArrayOutputStream, ((PigeonTransactionCommand) obj).toList());
            } else {
                super.writeValue(byteArrayOutputStream, obj);
            }
        }
    }

    public static final class FirestorePigeonFirebaseApp {
        private String appName;
        private String databaseURL;
        private PigeonFirebaseSettings settings;

        public static final class Builder {
            private String appName;
            private String databaseURL;
            private PigeonFirebaseSettings settings;

            public FirestorePigeonFirebaseApp build() {
                FirestorePigeonFirebaseApp firestorePigeonFirebaseApp = new FirestorePigeonFirebaseApp();
                firestorePigeonFirebaseApp.setAppName(this.appName);
                firestorePigeonFirebaseApp.setSettings(this.settings);
                firestorePigeonFirebaseApp.setDatabaseURL(this.databaseURL);
                return firestorePigeonFirebaseApp;
            }

            public Builder setAppName(String str) {
                this.appName = str;
                return this;
            }

            public Builder setDatabaseURL(String str) {
                this.databaseURL = str;
                return this;
            }

            public Builder setSettings(PigeonFirebaseSettings pigeonFirebaseSettings) {
                this.settings = pigeonFirebaseSettings;
                return this;
            }
        }

        public static FirestorePigeonFirebaseApp fromList(ArrayList<Object> arrayList) {
            PigeonFirebaseSettings pigeonFirebaseSettings;
            FirestorePigeonFirebaseApp firestorePigeonFirebaseApp = new FirestorePigeonFirebaseApp();
            firestorePigeonFirebaseApp.setAppName((String) arrayList.get(0));
            Object obj = arrayList.get(1);
            if (obj == null) {
                pigeonFirebaseSettings = null;
            } else {
                pigeonFirebaseSettings = PigeonFirebaseSettings.fromList((ArrayList) obj);
            }
            firestorePigeonFirebaseApp.setSettings(pigeonFirebaseSettings);
            firestorePigeonFirebaseApp.setDatabaseURL((String) arrayList.get(2));
            return firestorePigeonFirebaseApp;
        }

        public String getAppName() {
            return this.appName;
        }

        public String getDatabaseURL() {
            return this.databaseURL;
        }

        public PigeonFirebaseSettings getSettings() {
            return this.settings;
        }

        public void setAppName(String str) {
            if (str != null) {
                this.appName = str;
                return;
            }
            throw new IllegalStateException("Nonnull field \"appName\" is null.");
        }

        public void setDatabaseURL(String str) {
            if (str != null) {
                this.databaseURL = str;
                return;
            }
            throw new IllegalStateException("Nonnull field \"databaseURL\" is null.");
        }

        public void setSettings(PigeonFirebaseSettings pigeonFirebaseSettings) {
            if (pigeonFirebaseSettings != null) {
                this.settings = pigeonFirebaseSettings;
                return;
            }
            throw new IllegalStateException("Nonnull field \"settings\" is null.");
        }

        public ArrayList<Object> toList() {
            ArrayList<Object> arrayList;
            ArrayList<Object> arrayList2 = new ArrayList<>(3);
            arrayList2.add(this.appName);
            PigeonFirebaseSettings pigeonFirebaseSettings = this.settings;
            if (pigeonFirebaseSettings == null) {
                arrayList = null;
            } else {
                arrayList = pigeonFirebaseSettings.toList();
            }
            arrayList2.add(arrayList);
            arrayList2.add(this.databaseURL);
            return arrayList2;
        }
    }

    public static class FlutterError extends RuntimeException {
        public final String code;
        public final Object details;

        public FlutterError(String str, String str2, Object obj) {
            super(str2);
            this.code = str;
            this.details = obj;
        }
    }

    public enum ListenSource {
        DEFAULT_SOURCE(0),
        CACHE(1);
        
        final int index;

        private ListenSource(int i6) {
            this.index = i6;
        }
    }

    public enum PersistenceCacheIndexManagerRequest {
        ENABLE_INDEX_AUTO_CREATION(0),
        DISABLE_INDEX_AUTO_CREATION(1),
        DELETE_ALL_INDEXES(2);
        
        final int index;

        private PersistenceCacheIndexManagerRequest(int i6) {
            this.index = i6;
        }
    }

    public static final class PigeonDocumentChange {
        private PigeonDocumentSnapshot document;
        private Long newIndex;
        private Long oldIndex;
        private DocumentChangeType type;

        public static final class Builder {
            private PigeonDocumentSnapshot document;
            private Long newIndex;
            private Long oldIndex;
            private DocumentChangeType type;

            public PigeonDocumentChange build() {
                PigeonDocumentChange pigeonDocumentChange = new PigeonDocumentChange();
                pigeonDocumentChange.setType(this.type);
                pigeonDocumentChange.setDocument(this.document);
                pigeonDocumentChange.setOldIndex(this.oldIndex);
                pigeonDocumentChange.setNewIndex(this.newIndex);
                return pigeonDocumentChange;
            }

            public Builder setDocument(PigeonDocumentSnapshot pigeonDocumentSnapshot) {
                this.document = pigeonDocumentSnapshot;
                return this;
            }

            public Builder setNewIndex(Long l5) {
                this.newIndex = l5;
                return this;
            }

            public Builder setOldIndex(Long l5) {
                this.oldIndex = l5;
                return this;
            }

            public Builder setType(DocumentChangeType documentChangeType) {
                this.type = documentChangeType;
                return this;
            }
        }

        public static PigeonDocumentChange fromList(ArrayList<Object> arrayList) {
            PigeonDocumentSnapshot pigeonDocumentSnapshot;
            Long l5;
            long j;
            long j5;
            PigeonDocumentChange pigeonDocumentChange = new PigeonDocumentChange();
            pigeonDocumentChange.setType(DocumentChangeType.values()[((Integer) arrayList.get(0)).intValue()]);
            Object obj = arrayList.get(1);
            Long l6 = null;
            if (obj == null) {
                pigeonDocumentSnapshot = null;
            } else {
                pigeonDocumentSnapshot = PigeonDocumentSnapshot.fromList((ArrayList) obj);
            }
            pigeonDocumentChange.setDocument(pigeonDocumentSnapshot);
            Object obj2 = arrayList.get(2);
            if (obj2 == null) {
                l5 = null;
            } else {
                if (obj2 instanceof Integer) {
                    j5 = (long) ((Integer) obj2).intValue();
                } else {
                    j5 = ((Long) obj2).longValue();
                }
                l5 = Long.valueOf(j5);
            }
            pigeonDocumentChange.setOldIndex(l5);
            Object obj3 = arrayList.get(3);
            if (obj3 != null) {
                if (obj3 instanceof Integer) {
                    j = (long) ((Integer) obj3).intValue();
                } else {
                    j = ((Long) obj3).longValue();
                }
                l6 = Long.valueOf(j);
            }
            pigeonDocumentChange.setNewIndex(l6);
            return pigeonDocumentChange;
        }

        public PigeonDocumentSnapshot getDocument() {
            return this.document;
        }

        public Long getNewIndex() {
            return this.newIndex;
        }

        public Long getOldIndex() {
            return this.oldIndex;
        }

        public DocumentChangeType getType() {
            return this.type;
        }

        public void setDocument(PigeonDocumentSnapshot pigeonDocumentSnapshot) {
            if (pigeonDocumentSnapshot != null) {
                this.document = pigeonDocumentSnapshot;
                return;
            }
            throw new IllegalStateException("Nonnull field \"document\" is null.");
        }

        public void setNewIndex(Long l5) {
            if (l5 != null) {
                this.newIndex = l5;
                return;
            }
            throw new IllegalStateException("Nonnull field \"newIndex\" is null.");
        }

        public void setOldIndex(Long l5) {
            if (l5 != null) {
                this.oldIndex = l5;
                return;
            }
            throw new IllegalStateException("Nonnull field \"oldIndex\" is null.");
        }

        public void setType(DocumentChangeType documentChangeType) {
            if (documentChangeType != null) {
                this.type = documentChangeType;
                return;
            }
            throw new IllegalStateException("Nonnull field \"type\" is null.");
        }

        public ArrayList<Object> toList() {
            Integer num;
            ArrayList<Object> arrayList = new ArrayList<>(4);
            DocumentChangeType documentChangeType = this.type;
            ArrayList<Object> arrayList2 = null;
            if (documentChangeType == null) {
                num = null;
            } else {
                num = Integer.valueOf(documentChangeType.index);
            }
            arrayList.add(num);
            PigeonDocumentSnapshot pigeonDocumentSnapshot = this.document;
            if (pigeonDocumentSnapshot != null) {
                arrayList2 = pigeonDocumentSnapshot.toList();
            }
            arrayList.add(arrayList2);
            arrayList.add(this.oldIndex);
            arrayList.add(this.newIndex);
            return arrayList;
        }
    }

    public static final class PigeonDocumentOption {
        private Boolean merge;
        private List<List<String>> mergeFields;

        public static final class Builder {
            private Boolean merge;
            private List<List<String>> mergeFields;

            public PigeonDocumentOption build() {
                PigeonDocumentOption pigeonDocumentOption = new PigeonDocumentOption();
                pigeonDocumentOption.setMerge(this.merge);
                pigeonDocumentOption.setMergeFields(this.mergeFields);
                return pigeonDocumentOption;
            }

            public Builder setMerge(Boolean bool) {
                this.merge = bool;
                return this;
            }

            public Builder setMergeFields(List<List<String>> list) {
                this.mergeFields = list;
                return this;
            }
        }

        public static PigeonDocumentOption fromList(ArrayList<Object> arrayList) {
            PigeonDocumentOption pigeonDocumentOption = new PigeonDocumentOption();
            pigeonDocumentOption.setMerge((Boolean) arrayList.get(0));
            pigeonDocumentOption.setMergeFields((List) arrayList.get(1));
            return pigeonDocumentOption;
        }

        public Boolean getMerge() {
            return this.merge;
        }

        public List<List<String>> getMergeFields() {
            return this.mergeFields;
        }

        public void setMerge(Boolean bool) {
            this.merge = bool;
        }

        public void setMergeFields(List<List<String>> list) {
            this.mergeFields = list;
        }

        public ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(2);
            arrayList.add(this.merge);
            arrayList.add(this.mergeFields);
            return arrayList;
        }
    }

    public static final class PigeonDocumentSnapshot {
        private Map<String, Object> data;
        private PigeonSnapshotMetadata metadata;
        private String path;

        public static final class Builder {
            private Map<String, Object> data;
            private PigeonSnapshotMetadata metadata;
            private String path;

            public PigeonDocumentSnapshot build() {
                PigeonDocumentSnapshot pigeonDocumentSnapshot = new PigeonDocumentSnapshot();
                pigeonDocumentSnapshot.setPath(this.path);
                pigeonDocumentSnapshot.setData(this.data);
                pigeonDocumentSnapshot.setMetadata(this.metadata);
                return pigeonDocumentSnapshot;
            }

            public Builder setData(Map<String, Object> map) {
                this.data = map;
                return this;
            }

            public Builder setMetadata(PigeonSnapshotMetadata pigeonSnapshotMetadata) {
                this.metadata = pigeonSnapshotMetadata;
                return this;
            }

            public Builder setPath(String str) {
                this.path = str;
                return this;
            }
        }

        public static PigeonDocumentSnapshot fromList(ArrayList<Object> arrayList) {
            PigeonSnapshotMetadata pigeonSnapshotMetadata;
            PigeonDocumentSnapshot pigeonDocumentSnapshot = new PigeonDocumentSnapshot();
            pigeonDocumentSnapshot.setPath((String) arrayList.get(0));
            pigeonDocumentSnapshot.setData((Map) arrayList.get(1));
            Object obj = arrayList.get(2);
            if (obj == null) {
                pigeonSnapshotMetadata = null;
            } else {
                pigeonSnapshotMetadata = PigeonSnapshotMetadata.fromList((ArrayList) obj);
            }
            pigeonDocumentSnapshot.setMetadata(pigeonSnapshotMetadata);
            return pigeonDocumentSnapshot;
        }

        public Map<String, Object> getData() {
            return this.data;
        }

        public PigeonSnapshotMetadata getMetadata() {
            return this.metadata;
        }

        public String getPath() {
            return this.path;
        }

        public void setData(Map<String, Object> map) {
            this.data = map;
        }

        public void setMetadata(PigeonSnapshotMetadata pigeonSnapshotMetadata) {
            if (pigeonSnapshotMetadata != null) {
                this.metadata = pigeonSnapshotMetadata;
                return;
            }
            throw new IllegalStateException("Nonnull field \"metadata\" is null.");
        }

        public void setPath(String str) {
            if (str != null) {
                this.path = str;
                return;
            }
            throw new IllegalStateException("Nonnull field \"path\" is null.");
        }

        public ArrayList<Object> toList() {
            ArrayList<Object> arrayList;
            ArrayList<Object> arrayList2 = new ArrayList<>(3);
            arrayList2.add(this.path);
            arrayList2.add(this.data);
            PigeonSnapshotMetadata pigeonSnapshotMetadata = this.metadata;
            if (pigeonSnapshotMetadata == null) {
                arrayList = null;
            } else {
                arrayList = pigeonSnapshotMetadata.toList();
            }
            arrayList2.add(arrayList);
            return arrayList2;
        }
    }

    public static final class PigeonFirebaseSettings {
        private Long cacheSizeBytes;
        private String host;
        private Boolean ignoreUndefinedProperties;
        private Boolean persistenceEnabled;
        private Boolean sslEnabled;

        public static final class Builder {
            private Long cacheSizeBytes;
            private String host;
            private Boolean ignoreUndefinedProperties;
            private Boolean persistenceEnabled;
            private Boolean sslEnabled;

            public PigeonFirebaseSettings build() {
                PigeonFirebaseSettings pigeonFirebaseSettings = new PigeonFirebaseSettings();
                pigeonFirebaseSettings.setPersistenceEnabled(this.persistenceEnabled);
                pigeonFirebaseSettings.setHost(this.host);
                pigeonFirebaseSettings.setSslEnabled(this.sslEnabled);
                pigeonFirebaseSettings.setCacheSizeBytes(this.cacheSizeBytes);
                pigeonFirebaseSettings.setIgnoreUndefinedProperties(this.ignoreUndefinedProperties);
                return pigeonFirebaseSettings;
            }

            public Builder setCacheSizeBytes(Long l5) {
                this.cacheSizeBytes = l5;
                return this;
            }

            public Builder setHost(String str) {
                this.host = str;
                return this;
            }

            public Builder setIgnoreUndefinedProperties(Boolean bool) {
                this.ignoreUndefinedProperties = bool;
                return this;
            }

            public Builder setPersistenceEnabled(Boolean bool) {
                this.persistenceEnabled = bool;
                return this;
            }

            public Builder setSslEnabled(Boolean bool) {
                this.sslEnabled = bool;
                return this;
            }
        }

        public static PigeonFirebaseSettings fromList(ArrayList<Object> arrayList) {
            Long l5;
            long j;
            PigeonFirebaseSettings pigeonFirebaseSettings = new PigeonFirebaseSettings();
            pigeonFirebaseSettings.setPersistenceEnabled((Boolean) arrayList.get(0));
            pigeonFirebaseSettings.setHost((String) arrayList.get(1));
            pigeonFirebaseSettings.setSslEnabled((Boolean) arrayList.get(2));
            Object obj = arrayList.get(3);
            if (obj == null) {
                l5 = null;
            } else {
                if (obj instanceof Integer) {
                    j = (long) ((Integer) obj).intValue();
                } else {
                    j = ((Long) obj).longValue();
                }
                l5 = Long.valueOf(j);
            }
            pigeonFirebaseSettings.setCacheSizeBytes(l5);
            pigeonFirebaseSettings.setIgnoreUndefinedProperties((Boolean) arrayList.get(4));
            return pigeonFirebaseSettings;
        }

        public Long getCacheSizeBytes() {
            return this.cacheSizeBytes;
        }

        public String getHost() {
            return this.host;
        }

        public Boolean getIgnoreUndefinedProperties() {
            return this.ignoreUndefinedProperties;
        }

        public Boolean getPersistenceEnabled() {
            return this.persistenceEnabled;
        }

        public Boolean getSslEnabled() {
            return this.sslEnabled;
        }

        public void setCacheSizeBytes(Long l5) {
            this.cacheSizeBytes = l5;
        }

        public void setHost(String str) {
            this.host = str;
        }

        public void setIgnoreUndefinedProperties(Boolean bool) {
            if (bool != null) {
                this.ignoreUndefinedProperties = bool;
                return;
            }
            throw new IllegalStateException("Nonnull field \"ignoreUndefinedProperties\" is null.");
        }

        public void setPersistenceEnabled(Boolean bool) {
            this.persistenceEnabled = bool;
        }

        public void setSslEnabled(Boolean bool) {
            this.sslEnabled = bool;
        }

        public ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(5);
            arrayList.add(this.persistenceEnabled);
            arrayList.add(this.host);
            arrayList.add(this.sslEnabled);
            arrayList.add(this.cacheSizeBytes);
            arrayList.add(this.ignoreUndefinedProperties);
            return arrayList;
        }
    }

    public static final class PigeonGetOptions {
        private ServerTimestampBehavior serverTimestampBehavior;
        private Source source;

        public static final class Builder {
            private ServerTimestampBehavior serverTimestampBehavior;
            private Source source;

            public PigeonGetOptions build() {
                PigeonGetOptions pigeonGetOptions = new PigeonGetOptions();
                pigeonGetOptions.setSource(this.source);
                pigeonGetOptions.setServerTimestampBehavior(this.serverTimestampBehavior);
                return pigeonGetOptions;
            }

            public Builder setServerTimestampBehavior(ServerTimestampBehavior serverTimestampBehavior2) {
                this.serverTimestampBehavior = serverTimestampBehavior2;
                return this;
            }

            public Builder setSource(Source source2) {
                this.source = source2;
                return this;
            }
        }

        public static PigeonGetOptions fromList(ArrayList<Object> arrayList) {
            PigeonGetOptions pigeonGetOptions = new PigeonGetOptions();
            pigeonGetOptions.setSource(Source.values()[((Integer) arrayList.get(0)).intValue()]);
            pigeonGetOptions.setServerTimestampBehavior(ServerTimestampBehavior.values()[((Integer) arrayList.get(1)).intValue()]);
            return pigeonGetOptions;
        }

        public ServerTimestampBehavior getServerTimestampBehavior() {
            return this.serverTimestampBehavior;
        }

        public Source getSource() {
            return this.source;
        }

        public void setServerTimestampBehavior(ServerTimestampBehavior serverTimestampBehavior2) {
            if (serverTimestampBehavior2 != null) {
                this.serverTimestampBehavior = serverTimestampBehavior2;
                return;
            }
            throw new IllegalStateException("Nonnull field \"serverTimestampBehavior\" is null.");
        }

        public void setSource(Source source2) {
            if (source2 != null) {
                this.source = source2;
                return;
            }
            throw new IllegalStateException("Nonnull field \"source\" is null.");
        }

        public ArrayList<Object> toList() {
            Integer num;
            ArrayList<Object> arrayList = new ArrayList<>(2);
            Source source2 = this.source;
            Integer num2 = null;
            if (source2 == null) {
                num = null;
            } else {
                num = Integer.valueOf(source2.index);
            }
            arrayList.add(num);
            ServerTimestampBehavior serverTimestampBehavior2 = this.serverTimestampBehavior;
            if (serverTimestampBehavior2 != null) {
                num2 = Integer.valueOf(serverTimestampBehavior2.index);
            }
            arrayList.add(num2);
            return arrayList;
        }
    }

    public static final class PigeonQueryParameters {
        private List<Object> endAt;
        private List<Object> endBefore;
        private Map<String, Object> filters;
        private Long limit;
        private Long limitToLast;
        private List<List<Object>> orderBy;
        private List<Object> startAfter;
        private List<Object> startAt;
        private List<List<Object>> where;

        public static final class Builder {
            private List<Object> endAt;
            private List<Object> endBefore;
            private Map<String, Object> filters;
            private Long limit;
            private Long limitToLast;
            private List<List<Object>> orderBy;
            private List<Object> startAfter;
            private List<Object> startAt;
            private List<List<Object>> where;

            public PigeonQueryParameters build() {
                PigeonQueryParameters pigeonQueryParameters = new PigeonQueryParameters();
                pigeonQueryParameters.setWhere(this.where);
                pigeonQueryParameters.setOrderBy(this.orderBy);
                pigeonQueryParameters.setLimit(this.limit);
                pigeonQueryParameters.setLimitToLast(this.limitToLast);
                pigeonQueryParameters.setStartAt(this.startAt);
                pigeonQueryParameters.setStartAfter(this.startAfter);
                pigeonQueryParameters.setEndAt(this.endAt);
                pigeonQueryParameters.setEndBefore(this.endBefore);
                pigeonQueryParameters.setFilters(this.filters);
                return pigeonQueryParameters;
            }

            public Builder setEndAt(List<Object> list) {
                this.endAt = list;
                return this;
            }

            public Builder setEndBefore(List<Object> list) {
                this.endBefore = list;
                return this;
            }

            public Builder setFilters(Map<String, Object> map) {
                this.filters = map;
                return this;
            }

            public Builder setLimit(Long l5) {
                this.limit = l5;
                return this;
            }

            public Builder setLimitToLast(Long l5) {
                this.limitToLast = l5;
                return this;
            }

            public Builder setOrderBy(List<List<Object>> list) {
                this.orderBy = list;
                return this;
            }

            public Builder setStartAfter(List<Object> list) {
                this.startAfter = list;
                return this;
            }

            public Builder setStartAt(List<Object> list) {
                this.startAt = list;
                return this;
            }

            public Builder setWhere(List<List<Object>> list) {
                this.where = list;
                return this;
            }
        }

        public static PigeonQueryParameters fromList(ArrayList<Object> arrayList) {
            Long l5;
            long j;
            long j5;
            PigeonQueryParameters pigeonQueryParameters = new PigeonQueryParameters();
            pigeonQueryParameters.setWhere((List) arrayList.get(0));
            pigeonQueryParameters.setOrderBy((List) arrayList.get(1));
            Object obj = arrayList.get(2);
            Long l6 = null;
            if (obj == null) {
                l5 = null;
            } else {
                if (obj instanceof Integer) {
                    j5 = (long) ((Integer) obj).intValue();
                } else {
                    j5 = ((Long) obj).longValue();
                }
                l5 = Long.valueOf(j5);
            }
            pigeonQueryParameters.setLimit(l5);
            Object obj2 = arrayList.get(3);
            if (obj2 != null) {
                if (obj2 instanceof Integer) {
                    j = (long) ((Integer) obj2).intValue();
                } else {
                    j = ((Long) obj2).longValue();
                }
                l6 = Long.valueOf(j);
            }
            pigeonQueryParameters.setLimitToLast(l6);
            pigeonQueryParameters.setStartAt((List) arrayList.get(4));
            pigeonQueryParameters.setStartAfter((List) arrayList.get(5));
            pigeonQueryParameters.setEndAt((List) arrayList.get(6));
            pigeonQueryParameters.setEndBefore((List) arrayList.get(7));
            pigeonQueryParameters.setFilters((Map) arrayList.get(8));
            return pigeonQueryParameters;
        }

        public List<Object> getEndAt() {
            return this.endAt;
        }

        public List<Object> getEndBefore() {
            return this.endBefore;
        }

        public Map<String, Object> getFilters() {
            return this.filters;
        }

        public Long getLimit() {
            return this.limit;
        }

        public Long getLimitToLast() {
            return this.limitToLast;
        }

        public List<List<Object>> getOrderBy() {
            return this.orderBy;
        }

        public List<Object> getStartAfter() {
            return this.startAfter;
        }

        public List<Object> getStartAt() {
            return this.startAt;
        }

        public List<List<Object>> getWhere() {
            return this.where;
        }

        public void setEndAt(List<Object> list) {
            this.endAt = list;
        }

        public void setEndBefore(List<Object> list) {
            this.endBefore = list;
        }

        public void setFilters(Map<String, Object> map) {
            this.filters = map;
        }

        public void setLimit(Long l5) {
            this.limit = l5;
        }

        public void setLimitToLast(Long l5) {
            this.limitToLast = l5;
        }

        public void setOrderBy(List<List<Object>> list) {
            this.orderBy = list;
        }

        public void setStartAfter(List<Object> list) {
            this.startAfter = list;
        }

        public void setStartAt(List<Object> list) {
            this.startAt = list;
        }

        public void setWhere(List<List<Object>> list) {
            this.where = list;
        }

        public ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(9);
            arrayList.add(this.where);
            arrayList.add(this.orderBy);
            arrayList.add(this.limit);
            arrayList.add(this.limitToLast);
            arrayList.add(this.startAt);
            arrayList.add(this.startAfter);
            arrayList.add(this.endAt);
            arrayList.add(this.endBefore);
            arrayList.add(this.filters);
            return arrayList;
        }
    }

    public static final class PigeonQuerySnapshot {
        private List<PigeonDocumentChange> documentChanges;
        private List<PigeonDocumentSnapshot> documents;
        private PigeonSnapshotMetadata metadata;

        public static final class Builder {
            private List<PigeonDocumentChange> documentChanges;
            private List<PigeonDocumentSnapshot> documents;
            private PigeonSnapshotMetadata metadata;

            public PigeonQuerySnapshot build() {
                PigeonQuerySnapshot pigeonQuerySnapshot = new PigeonQuerySnapshot();
                pigeonQuerySnapshot.setDocuments(this.documents);
                pigeonQuerySnapshot.setDocumentChanges(this.documentChanges);
                pigeonQuerySnapshot.setMetadata(this.metadata);
                return pigeonQuerySnapshot;
            }

            public Builder setDocumentChanges(List<PigeonDocumentChange> list) {
                this.documentChanges = list;
                return this;
            }

            public Builder setDocuments(List<PigeonDocumentSnapshot> list) {
                this.documents = list;
                return this;
            }

            public Builder setMetadata(PigeonSnapshotMetadata pigeonSnapshotMetadata) {
                this.metadata = pigeonSnapshotMetadata;
                return this;
            }
        }

        public static PigeonQuerySnapshot fromList(ArrayList<Object> arrayList) {
            PigeonSnapshotMetadata pigeonSnapshotMetadata;
            PigeonQuerySnapshot pigeonQuerySnapshot = new PigeonQuerySnapshot();
            pigeonQuerySnapshot.setDocuments((List) arrayList.get(0));
            pigeonQuerySnapshot.setDocumentChanges((List) arrayList.get(1));
            Object obj = arrayList.get(2);
            if (obj == null) {
                pigeonSnapshotMetadata = null;
            } else {
                pigeonSnapshotMetadata = PigeonSnapshotMetadata.fromList((ArrayList) obj);
            }
            pigeonQuerySnapshot.setMetadata(pigeonSnapshotMetadata);
            return pigeonQuerySnapshot;
        }

        public List<PigeonDocumentChange> getDocumentChanges() {
            return this.documentChanges;
        }

        public List<PigeonDocumentSnapshot> getDocuments() {
            return this.documents;
        }

        public PigeonSnapshotMetadata getMetadata() {
            return this.metadata;
        }

        public void setDocumentChanges(List<PigeonDocumentChange> list) {
            if (list != null) {
                this.documentChanges = list;
                return;
            }
            throw new IllegalStateException("Nonnull field \"documentChanges\" is null.");
        }

        public void setDocuments(List<PigeonDocumentSnapshot> list) {
            if (list != null) {
                this.documents = list;
                return;
            }
            throw new IllegalStateException("Nonnull field \"documents\" is null.");
        }

        public void setMetadata(PigeonSnapshotMetadata pigeonSnapshotMetadata) {
            if (pigeonSnapshotMetadata != null) {
                this.metadata = pigeonSnapshotMetadata;
                return;
            }
            throw new IllegalStateException("Nonnull field \"metadata\" is null.");
        }

        public ArrayList<Object> toList() {
            ArrayList<Object> arrayList;
            ArrayList<Object> arrayList2 = new ArrayList<>(3);
            arrayList2.add(this.documents);
            arrayList2.add(this.documentChanges);
            PigeonSnapshotMetadata pigeonSnapshotMetadata = this.metadata;
            if (pigeonSnapshotMetadata == null) {
                arrayList = null;
            } else {
                arrayList = pigeonSnapshotMetadata.toList();
            }
            arrayList2.add(arrayList);
            return arrayList2;
        }
    }

    public static final class PigeonSnapshotMetadata {
        private Boolean hasPendingWrites;
        private Boolean isFromCache;

        public static final class Builder {
            private Boolean hasPendingWrites;
            private Boolean isFromCache;

            public PigeonSnapshotMetadata build() {
                PigeonSnapshotMetadata pigeonSnapshotMetadata = new PigeonSnapshotMetadata();
                pigeonSnapshotMetadata.setHasPendingWrites(this.hasPendingWrites);
                pigeonSnapshotMetadata.setIsFromCache(this.isFromCache);
                return pigeonSnapshotMetadata;
            }

            public Builder setHasPendingWrites(Boolean bool) {
                this.hasPendingWrites = bool;
                return this;
            }

            public Builder setIsFromCache(Boolean bool) {
                this.isFromCache = bool;
                return this;
            }
        }

        public static PigeonSnapshotMetadata fromList(ArrayList<Object> arrayList) {
            PigeonSnapshotMetadata pigeonSnapshotMetadata = new PigeonSnapshotMetadata();
            pigeonSnapshotMetadata.setHasPendingWrites((Boolean) arrayList.get(0));
            pigeonSnapshotMetadata.setIsFromCache((Boolean) arrayList.get(1));
            return pigeonSnapshotMetadata;
        }

        public Boolean getHasPendingWrites() {
            return this.hasPendingWrites;
        }

        public Boolean getIsFromCache() {
            return this.isFromCache;
        }

        public void setHasPendingWrites(Boolean bool) {
            if (bool != null) {
                this.hasPendingWrites = bool;
                return;
            }
            throw new IllegalStateException("Nonnull field \"hasPendingWrites\" is null.");
        }

        public void setIsFromCache(Boolean bool) {
            if (bool != null) {
                this.isFromCache = bool;
                return;
            }
            throw new IllegalStateException("Nonnull field \"isFromCache\" is null.");
        }

        public ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(2);
            arrayList.add(this.hasPendingWrites);
            arrayList.add(this.isFromCache);
            return arrayList;
        }
    }

    public static final class PigeonTransactionCommand {
        private Map<String, Object> data;
        private PigeonDocumentOption option;
        private String path;
        private PigeonTransactionType type;

        public static final class Builder {
            private Map<String, Object> data;
            private PigeonDocumentOption option;
            private String path;
            private PigeonTransactionType type;

            public PigeonTransactionCommand build() {
                PigeonTransactionCommand pigeonTransactionCommand = new PigeonTransactionCommand();
                pigeonTransactionCommand.setType(this.type);
                pigeonTransactionCommand.setPath(this.path);
                pigeonTransactionCommand.setData(this.data);
                pigeonTransactionCommand.setOption(this.option);
                return pigeonTransactionCommand;
            }

            public Builder setData(Map<String, Object> map) {
                this.data = map;
                return this;
            }

            public Builder setOption(PigeonDocumentOption pigeonDocumentOption) {
                this.option = pigeonDocumentOption;
                return this;
            }

            public Builder setPath(String str) {
                this.path = str;
                return this;
            }

            public Builder setType(PigeonTransactionType pigeonTransactionType) {
                this.type = pigeonTransactionType;
                return this;
            }
        }

        public static PigeonTransactionCommand fromList(ArrayList<Object> arrayList) {
            PigeonDocumentOption pigeonDocumentOption;
            PigeonTransactionCommand pigeonTransactionCommand = new PigeonTransactionCommand();
            pigeonTransactionCommand.setType(PigeonTransactionType.values()[((Integer) arrayList.get(0)).intValue()]);
            pigeonTransactionCommand.setPath((String) arrayList.get(1));
            pigeonTransactionCommand.setData((Map) arrayList.get(2));
            Object obj = arrayList.get(3);
            if (obj == null) {
                pigeonDocumentOption = null;
            } else {
                pigeonDocumentOption = PigeonDocumentOption.fromList((ArrayList) obj);
            }
            pigeonTransactionCommand.setOption(pigeonDocumentOption);
            return pigeonTransactionCommand;
        }

        public Map<String, Object> getData() {
            return this.data;
        }

        public PigeonDocumentOption getOption() {
            return this.option;
        }

        public String getPath() {
            return this.path;
        }

        public PigeonTransactionType getType() {
            return this.type;
        }

        public void setData(Map<String, Object> map) {
            this.data = map;
        }

        public void setOption(PigeonDocumentOption pigeonDocumentOption) {
            this.option = pigeonDocumentOption;
        }

        public void setPath(String str) {
            if (str != null) {
                this.path = str;
                return;
            }
            throw new IllegalStateException("Nonnull field \"path\" is null.");
        }

        public void setType(PigeonTransactionType pigeonTransactionType) {
            if (pigeonTransactionType != null) {
                this.type = pigeonTransactionType;
                return;
            }
            throw new IllegalStateException("Nonnull field \"type\" is null.");
        }

        public ArrayList<Object> toList() {
            Integer num;
            ArrayList<Object> arrayList = new ArrayList<>(4);
            PigeonTransactionType pigeonTransactionType = this.type;
            ArrayList<Object> arrayList2 = null;
            if (pigeonTransactionType == null) {
                num = null;
            } else {
                num = Integer.valueOf(pigeonTransactionType.index);
            }
            arrayList.add(num);
            arrayList.add(this.path);
            arrayList.add(this.data);
            PigeonDocumentOption pigeonDocumentOption = this.option;
            if (pigeonDocumentOption != null) {
                arrayList2 = pigeonDocumentOption.toList();
            }
            arrayList.add(arrayList2);
            return arrayList;
        }
    }

    public enum PigeonTransactionResult {
        SUCCESS(0),
        FAILURE(1);
        
        final int index;

        private PigeonTransactionResult(int i6) {
            this.index = i6;
        }
    }

    public enum PigeonTransactionType {
        GET(0),
        UPDATE(1),
        SET(2),
        DELETE_TYPE(3);
        
        final int index;

        private PigeonTransactionType(int i6) {
            this.index = i6;
        }
    }

    public interface Result<T> {
        void error(Throwable th);

        void success(T t4);
    }

    public enum ServerTimestampBehavior {
        NONE(0),
        ESTIMATE(1),
        PREVIOUS(2);
        
        final int index;

        private ServerTimestampBehavior(int i6) {
            this.index = i6;
        }
    }

    public enum Source {
        SERVER_AND_CACHE(0),
        SERVER(1),
        CACHE(2);
        
        final int index;

        private Source(int i6) {
            this.index = i6;
        }
    }

    public static ArrayList<Object> wrapError(Throwable th) {
        ArrayList<Object> arrayList = new ArrayList<>(3);
        if (th instanceof FlutterError) {
            FlutterError flutterError = (FlutterError) th;
            arrayList.add(flutterError.code);
            arrayList.add(flutterError.getMessage());
            arrayList.add(flutterError.details);
            return arrayList;
        }
        arrayList.add(th.toString());
        arrayList.add(th.getClass().getSimpleName());
        arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        return arrayList;
    }
}
