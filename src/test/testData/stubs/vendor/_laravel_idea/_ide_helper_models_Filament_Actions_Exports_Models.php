<?php //cca320eceeb376dfaa986693e0c0a65c104a84a592d842d5ec57929ab7d66b6a
/** @noinspection all */

namespace Filament\Actions\Exports\Models {

    use Illuminate\Database\Eloquent\Model;
    use Illuminate\Database\Eloquent\Relations\MorphTo;
    use Illuminate\Support\Carbon;
    use LaravelIdea\Helper\Filament\Actions\Exports\Models\_IH_Export_C;
    use LaravelIdea\Helper\Filament\Actions\Exports\Models\_IH_Export_QB;

    /**
     * @property int $id
     * @property Carbon|null $completed_at
     * @property string $file_disk
     * @property string|null $file_name
     * @property string $exporter
     * @property int $processed_rows
     * @property int $total_rows
     * @property int $successful_rows
     * @property int $user_id
     * @property Carbon|null $created_at
     * @property Carbon|null $updated_at
     * @property Model $user
     * @method MorphTo user()
     * @method static _IH_Export_QB onWriteConnection()
     * @method _IH_Export_QB newQuery()
     * @method static _IH_Export_QB on(null|string|\UnitEnum $connection = null)
     * @method static _IH_Export_QB query()
     * @method static _IH_Export_QB with(array|string $relations)
     * @method _IH_Export_QB newModelQuery()
     * @method false|int increment(string $column, float|int $amount = 1, array $extra = [])
     * @method false|int decrement(string $column, float|int $amount = 1, array $extra = [])
     * @method static _IH_Export_C|Export[] all($columns = ['*'])
     * @ownLinks user_id,\App\Models\User,id
     * @mixin _IH_Export_QB
     */
    class Export extends Model {}
}
