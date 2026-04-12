<?php //200f2167662b627cf37cf3d6262fdbfaad47f153c5e68d795b4fd8a88e39eda9
/** @noinspection all */

namespace Filament\Actions\Events {

    use Filament\Actions\Action;
    use Illuminate\Broadcasting\PendingBroadcast;

    /**
     * @method static void dispatch(Action $action)
     * @method static PendingBroadcast broadcast(Action $action)
     */
    class ActionCalled {}

    /**
     * @method static void dispatch(Action $action)
     * @method static PendingBroadcast broadcast(Action $action)
     */
    class ActionCalling {}
}

namespace Filament\Actions\Exports\Jobs {

    use Filament\Actions\Exports\Models\Export;
    use Illuminate\Foundation\Bus\PendingDispatch;
    use Illuminate\Support\Fluent;

    /**
     * @method static PendingDispatch dispatch(Export $export, array $columnMap, array $options = [])
     * @method static PendingDispatch|Fluent dispatchIf(boolean $bool, Export $export, array $columnMap, array $options = [])
     * @method static PendingDispatch|Fluent dispatchUnless(boolean $bool, Export $export, array $columnMap, array $options = [])
     * @method static mixed dispatchSync(Export $export, array $columnMap, array $options = [])
     * @method static void dispatchAfterResponse(Export $export, array $columnMap, array $options = [])
     */
    class CreateXlsxFile {}

    /**
     * @method static PendingDispatch dispatch(Export $export, array $columnMap, array $formats, array $options, string $authGuard)
     * @method static PendingDispatch|Fluent dispatchIf(boolean $bool, Export $export, array $columnMap, array $formats, array $options, string $authGuard)
     * @method static PendingDispatch|Fluent dispatchUnless(boolean $bool, Export $export, array $columnMap, array $formats, array $options, string $authGuard)
     * @method static mixed dispatchSync(Export $export, array $columnMap, array $formats, array $options, string $authGuard)
     * @method static void dispatchAfterResponse(Export $export, array $columnMap, array $formats, array $options, string $authGuard)
     */
    class ExportCompletion {}

    /**
     * @method static PendingDispatch dispatch(Export $export, string $query, array $records, int $page, array $columnMap, array $options = [])
     * @method static PendingDispatch|Fluent dispatchIf(boolean $bool, Export $export, string $query, array $records, int $page, array $columnMap, array $options = [])
     * @method static PendingDispatch|Fluent dispatchUnless(boolean $bool, Export $export, string $query, array $records, int $page, array $columnMap, array $options = [])
     * @method static mixed dispatchSync(Export $export, string $query, array $records, int $page, array $columnMap, array $options = [])
     * @method static void dispatchAfterResponse(Export $export, string $query, array $records, int $page, array $columnMap, array $options = [])
     */
    class ExportCsv {}

    /**
     * @method static PendingDispatch dispatch(Export $export, string $query, array $columnMap, array $options = [], int $chunkSize = 100, array|null $records = null)
     * @method static PendingDispatch|Fluent dispatchIf(boolean $bool, Export $export, string $query, array $columnMap, array $options = [], int $chunkSize = 100, array|null $records = null)
     * @method static PendingDispatch|Fluent dispatchUnless(boolean $bool, Export $export, string $query, array $columnMap, array $options = [], int $chunkSize = 100, array|null $records = null)
     * @method static mixed dispatchSync(Export $export, string $query, array $columnMap, array $options = [], int $chunkSize = 100, array|null $records = null)
     * @method static void dispatchAfterResponse(Export $export, string $query, array $columnMap, array $options = [], int $chunkSize = 100, array|null $records = null)
     */
    class PrepareCsvExport {}
}

namespace Filament\Actions\Imports\Events {

    use Filament\Actions\Imports\Models\Import;
    use Illuminate\Broadcasting\PendingBroadcast;

    /**
     * @method static void dispatch(Import $import, array $columnMap, array $options, int $processedRows, int $successfulRows)
     * @method static PendingBroadcast broadcast(Import $import, array $columnMap, array $options, int $processedRows, int $successfulRows)
     */
    class ImportChunkProcessed {}

    /**
     * @method static void dispatch(Import $import, array $columnMap, array $options)
     * @method static PendingBroadcast broadcast(Import $import, array $columnMap, array $options)
     */
    class ImportCompleted {}

    /**
     * @method static void dispatch(Import $import, array $columnMap, array $options)
     * @method static PendingBroadcast broadcast(Import $import, array $columnMap, array $options)
     */
    class ImportStarted {}
}

namespace Filament\Actions\Imports\Jobs {

    use Filament\Actions\Imports\Models\Import;
    use Illuminate\Foundation\Bus\PendingDispatch;
    use Illuminate\Support\Fluent;

    /**
     * @method static PendingDispatch dispatch(Import $import, array|string $rows, array $columnMap, array $options = [])
     * @method static PendingDispatch|Fluent dispatchIf(boolean $bool, Import $import, array|string $rows, array $columnMap, array $options = [])
     * @method static PendingDispatch|Fluent dispatchUnless(boolean $bool, Import $import, array|string $rows, array $columnMap, array $options = [])
     * @method static mixed dispatchSync(Import $import, array|string $rows, array $columnMap, array $options = [])
     * @method static void dispatchAfterResponse(Import $import, array|string $rows, array $columnMap, array $options = [])
     */
    class ImportCsv {}
}

namespace Filament\Events {

    use Filament\Models\Contracts\HasTenants;
    use Illuminate\Broadcasting\PendingBroadcast;
    use Illuminate\Contracts\Auth\Authenticatable;
    use Illuminate\Database\Eloquent\Model;

    /**
     * @method static void dispatch(Model $tenant, HasTenants|Authenticatable|Model $user)
     * @method static PendingBroadcast broadcast(Model $tenant, HasTenants|Authenticatable|Model $user)
     */
    class TenantSet {}
}

namespace Filament\Notifications\Events {

    use Illuminate\Broadcasting\PendingBroadcast;
    use Illuminate\Contracts\Auth\Authenticatable;
    use Illuminate\Database\Eloquent\Model;

    /**
     * @method static void dispatch(Authenticatable|Model $user)
     * @method static PendingBroadcast broadcast(Authenticatable|Model $user)
     */
    class DatabaseNotificationsSent {}
}

namespace Filament\Resources\Events {

    use Filament\Resources\Pages\Page;
    use Illuminate\Broadcasting\PendingBroadcast;
    use Illuminate\Database\Eloquent\Model;

    /**
     * @method static void dispatch(Model $record, array $data, Page $page)
     * @method static PendingBroadcast broadcast(Model $record, array $data, Page $page)
     */
    class RecordCreated {}

    /**
     * @method static void dispatch(Model $record, array $data, Page $page)
     * @method static PendingBroadcast broadcast(Model $record, array $data, Page $page)
     */
    class RecordSaved {}

    /**
     * @method static void dispatch(Model $record, array $data, Page $page)
     * @method static PendingBroadcast broadcast(Model $record, array $data, Page $page)
     */
    class RecordUpdated {}
}

namespace Illuminate\Broadcasting {

    /**
     * @method static void dispatch(array|Channel|string $channels)
     * @method static PendingBroadcast broadcast(array|Channel|string $channels)
     */
    class AnonymousEvent {}
}

namespace Illuminate\Bus {

    use Illuminate\Foundation\Bus\PendingDispatch;
    use Illuminate\Support\Fluent;

    /**
     * @method static PendingDispatch dispatch(PendingBatch $batch)
     * @method static PendingDispatch|Fluent dispatchIf(boolean $bool, PendingBatch $batch)
     * @method static PendingDispatch|Fluent dispatchUnless(boolean $bool, PendingBatch $batch)
     * @method static mixed dispatchSync(PendingBatch $batch)
     * @method static void dispatchAfterResponse(PendingBatch $batch)
     */
    class ChainedBatch {}
}

namespace Illuminate\Foundation\Console {

    use Illuminate\Foundation\Bus\PendingDispatch;
    use Illuminate\Support\Fluent;

    /**
     * @method static PendingDispatch dispatch(array $data)
     * @method static PendingDispatch|Fluent dispatchIf(boolean $bool, array $data)
     * @method static PendingDispatch|Fluent dispatchUnless(boolean $bool, array $data)
     * @method static mixed dispatchSync(array $data)
     * @method static void dispatchAfterResponse(array $data)
     */
    class QueuedCommand {}
}

namespace Illuminate\Foundation\Events {

    use Illuminate\Broadcasting\PendingBroadcast;

    /**
     * @method static void dispatch(array $stubs)
     * @method static PendingBroadcast broadcast(array $stubs)
     */
    class PublishingStubs {}
}

namespace Illuminate\Queue {

    use Illuminate\Foundation\Bus\PendingDispatch;
    use Illuminate\Support\Fluent;
    use Laravel\SerializableClosure\SerializableClosure;

    /**
     * @method static PendingDispatch dispatch(SerializableClosure $closure)
     * @method static PendingDispatch|Fluent dispatchIf(boolean $bool, SerializableClosure $closure)
     * @method static PendingDispatch|Fluent dispatchUnless(boolean $bool, SerializableClosure $closure)
     * @method static mixed dispatchSync(SerializableClosure $closure)
     * @method static void dispatchAfterResponse(SerializableClosure $closure)
     */
    class CallQueuedClosure {}
}
