<?php //cdb32f80011612397eeefec44aca3925812df8d890664a31a11d029b230df1ba
/** @noinspection all */

namespace LaravelIdea\Helper\Filament\Actions\Exports\Models {

    use Filament\Actions\Exports\Models\Export;
    use Illuminate\Contracts\Database\Query\Expression;
    use Illuminate\Contracts\Support\Arrayable;
    use Illuminate\Pagination\LengthAwarePaginator;
    use Illuminate\Pagination\Paginator;
    use Illuminate\Support\Collection;
    use LaravelIdea\Helper\_BaseBuilder;
    use LaravelIdea\Helper\_BaseCollection;
    
    /**
     * @method Export getOrPut($key, \Closure $value)
     * @method Export|$this shift(int $count = 1)
     * @method Export firstOrFail(callable|string $key = null, $operator = null, $value = null)
     * @method Export|$this pop(int $count = 1)
     * @method Export|null pull(int|string $key, \Closure $default = null)
     * @method Export|null last(callable|null $callback = null, \Closure $default = null)
     * @method Export|$this random(callable|int|null $number = null, bool $preserveKeys = false)
     * @method Export sole(callable|null|string $key = null, $operator = null, $value = null)
     * @method Export|null get(int|null|string $key, \Closure $default = null)
     * @method Export|null first(callable|null $callback = null, \Closure $default = null)
     * @method Export|null firstWhere(callable|string $key, $operator = null, $value = null)
     * @method Export|null find($key, $default = null)
     * @method Export[] all()
     */
    class _IH_Export_C extends _BaseCollection {
        /**
         * @param int $size
         * @param bool $preserveKeys
         * @return Export[][]|Collection<_IH_Export_C>
         */
        public function chunk($size, $preserveKeys = true)
        {
            return [];
        }
    }
    
    /**
     * @method _IH_Export_QB whereId($value)
     * @method _IH_Export_QB whereCompletedAt($value)
     * @method _IH_Export_QB whereFileDisk($value)
     * @method _IH_Export_QB whereFileName($value)
     * @method _IH_Export_QB whereExporter($value)
     * @method _IH_Export_QB whereProcessedRows($value)
     * @method _IH_Export_QB whereTotalRows($value)
     * @method _IH_Export_QB whereSuccessfulRows($value)
     * @method _IH_Export_QB whereUserId($value)
     * @method _IH_Export_QB whereCreatedAt($value)
     * @method _IH_Export_QB whereUpdatedAt($value)
     * @method Export create(array $attributes = [])
     * @method Export createOrFirst(array $attributes = [], array|\Closure $values = [])
     * @method Export createOrRestore($attributes = [], $values = [])
     * @method Export createQuietly(array $attributes = [])
     * @method _IH_Export_C|Export[] cursor()
     * @method Export[] eagerLoadRelations(array $models)
     * @method Export|null|_IH_Export_C|Export[] find($id, array|string $columns = ['*'])
     * @method _IH_Export_C|Export[] findMany(array|Arrayable $ids, array|string $columns = ['*'])
     * @method Export|_IH_Export_C|Export[] findOr($id, \Closure|string|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Export|_IH_Export_C|Export[] findOrFail($id, array|string $columns = ['*'])
     * @method Export|_IH_Export_C|Export[] findOrNew($id, array|string $columns = ['*'])
     * @method Export findSole($id, array|string $columns = ['*'])
     * @method Export|null first(array|string $columns = ['*'])
     * @method Export firstOr(\Closure|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Export firstOrCreate(array $attributes = [], array|\Closure $values = [])
     * @method Export firstOrFail(array|string $columns = ['*'])
     * @method Export firstOrNew(array $attributes = [], array $values = [])
     * @method Export|null firstWhere(array|\Closure|Expression|string $column, $operator = null, $value = null, string $boolean = 'and')
     * @method Export forceCreate(array $attributes)
     * @method Export forceCreateQuietly(array $attributes = [])
     * @method _IH_Export_C|Export[] fromQuery(string $query, array $bindings = [])
     * @method _IH_Export_C|Export[] get(array|string $columns = ['*'])
     * @method Export getModel()
     * @method Export[] getModels(array|string $columns = ['*'])
     * @method _IH_Export_C|Export[] hydrate(array $items)
     * @method Export incrementOrCreate(array $attributes, string $column = 'count', float|int $default = 1, float|int $step = 1, array $extra = [])
     * @method _IH_Export_C|Export[] lazy(int $chunkSize = 1000)
     * @method _IH_Export_C|Export[] lazyById(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method _IH_Export_C|Export[] lazyByIdDesc(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method Export make(array $attributes = [])
     * @method Export newModelInstance(array $attributes = [])
     * @method LengthAwarePaginator|Export[]|_IH_Export_C paginate(\Closure|int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null, \Closure|int|null $total = null)
     * @method Export restoreOrCreate($attributes = [], $values = [])
     * @method Paginator|Export[]|_IH_Export_C simplePaginate(int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null)
     * @method Export sole(array|string $columns = ['*'])
     * @method Export updateOrCreate(array $attributes, array $values = [])
     */
    class _IH_Export_QB extends _BaseBuilder {}
}