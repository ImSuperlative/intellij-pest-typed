<?php //f5434e0ae5e2d035a90980078ac0f186b6d934f940c718251590912bf64151d0
/** @noinspection all */

namespace LaravelIdea\Helper\App\Models {

    use App\Models\Announcement;
    use App\Models\Budget;
    use App\Models\BudgetItem;
    use App\Models\Contract;
    use App\Models\Department;
    use App\Models\Desk;
    use App\Models\Employee;
    use App\Models\EmployeeProject;
    use App\Models\Equipment;
    use App\Models\Expense;
    use App\Models\LeaveRequest;
    use App\Models\Location;
    use App\Models\Organization;
    use App\Models\Policy;
    use App\Models\Project;
    use App\Models\Role;
    use App\Models\Team;
    use App\Models\Timesheet;
    use App\Models\User;
    use Illuminate\Contracts\Database\Query\Expression;
    use Illuminate\Contracts\Support\Arrayable;
    use Illuminate\Pagination\LengthAwarePaginator;
    use Illuminate\Pagination\Paginator;
    use Illuminate\Support\Collection;
    use LaravelIdea\Helper\_BaseBuilder;
    use LaravelIdea\Helper\_BaseCollection;
    
    /**
     * @method Announcement getOrPut($key, \Closure $value)
     * @method Announcement|$this shift(int $count = 1)
     * @method Announcement firstOrFail(callable|string $key = null, $operator = null, $value = null)
     * @method Announcement|$this pop(int $count = 1)
     * @method Announcement|null pull(int|string $key, \Closure $default = null)
     * @method Announcement|null last(callable|null $callback = null, \Closure $default = null)
     * @method Announcement|$this random(callable|int|null $number = null, bool $preserveKeys = false)
     * @method Announcement sole(callable|null|string $key = null, $operator = null, $value = null)
     * @method Announcement|null get(int|null|string $key, \Closure $default = null)
     * @method Announcement|null first(callable|null $callback = null, \Closure $default = null)
     * @method Announcement|null firstWhere(callable|string $key, $operator = null, $value = null)
     * @method Announcement|null find($key, $default = null)
     * @method Announcement[] all()
     */
    class _IH_Announcement_C extends _BaseCollection {
        /**
         * @param int $size
         * @param bool $preserveKeys
         * @return Announcement[][]|Collection<_IH_Announcement_C>
         */
        public function chunk($size, $preserveKeys = true)
        {
            return [];
        }
    }
    
    /**
     * @method _IH_Announcement_QB whereId($value)
     * @method _IH_Announcement_QB whereOrganizationId($value)
     * @method _IH_Announcement_QB whereTitle($value)
     * @method _IH_Announcement_QB whereBody($value)
     * @method _IH_Announcement_QB wherePublishedAt($value)
     * @method _IH_Announcement_QB whereIsPinned($value)
     * @method _IH_Announcement_QB whereCreatedAt($value)
     * @method _IH_Announcement_QB whereUpdatedAt($value)
     * @method Announcement create(array $attributes = [])
     * @method Announcement createOrFirst(array $attributes = [], array|\Closure $values = [])
     * @method Announcement createOrRestore($attributes = [], $values = [])
     * @method Announcement createQuietly(array $attributes = [])
     * @method _IH_Announcement_C|Announcement[] cursor()
     * @method Announcement[] eagerLoadRelations(array $models)
     * @method Announcement|null|_IH_Announcement_C|Announcement[] find($id, array|string $columns = ['*'])
     * @method _IH_Announcement_C|Announcement[] findMany(array|Arrayable $ids, array|string $columns = ['*'])
     * @method Announcement|_IH_Announcement_C|Announcement[] findOr($id, \Closure|string|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Announcement|_IH_Announcement_C|Announcement[] findOrFail($id, array|string $columns = ['*'])
     * @method Announcement|_IH_Announcement_C|Announcement[] findOrNew($id, array|string $columns = ['*'])
     * @method Announcement findSole($id, array|string $columns = ['*'])
     * @method Announcement|null first(array|string $columns = ['*'])
     * @method Announcement firstOr(\Closure|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Announcement firstOrCreate(array $attributes = [], array|\Closure $values = [])
     * @method Announcement firstOrFail(array|string $columns = ['*'])
     * @method Announcement firstOrNew(array $attributes = [], array $values = [])
     * @method Announcement|null firstWhere(array|\Closure|Expression|string $column, $operator = null, $value = null, string $boolean = 'and')
     * @method Announcement forceCreate(array $attributes)
     * @method Announcement forceCreateQuietly(array $attributes = [])
     * @method _IH_Announcement_C|Announcement[] fromQuery(string $query, array $bindings = [])
     * @method _IH_Announcement_C|Announcement[] get(array|string $columns = ['*'])
     * @method Announcement getModel()
     * @method Announcement[] getModels(array|string $columns = ['*'])
     * @method _IH_Announcement_C|Announcement[] hydrate(array $items)
     * @method Announcement incrementOrCreate(array $attributes, string $column = 'count', float|int $default = 1, float|int $step = 1, array $extra = [])
     * @method _IH_Announcement_C|Announcement[] lazy(int $chunkSize = 1000)
     * @method _IH_Announcement_C|Announcement[] lazyById(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method _IH_Announcement_C|Announcement[] lazyByIdDesc(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method Announcement make(array $attributes = [])
     * @method Announcement newModelInstance(array $attributes = [])
     * @method LengthAwarePaginator|Announcement[]|_IH_Announcement_C paginate(\Closure|int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null, \Closure|int|null $total = null)
     * @method Announcement restoreOrCreate($attributes = [], $values = [])
     * @method Paginator|Announcement[]|_IH_Announcement_C simplePaginate(int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null)
     * @method Announcement sole(array|string $columns = ['*'])
     * @method Announcement updateOrCreate(array $attributes, array $values = [])
     */
    class _IH_Announcement_QB extends _BaseBuilder {}
    
    /**
     * @method BudgetItem getOrPut($key, \Closure $value)
     * @method BudgetItem|$this shift(int $count = 1)
     * @method BudgetItem firstOrFail(callable|string $key = null, $operator = null, $value = null)
     * @method BudgetItem|$this pop(int $count = 1)
     * @method BudgetItem|null pull(int|string $key, \Closure $default = null)
     * @method BudgetItem|null last(callable|null $callback = null, \Closure $default = null)
     * @method BudgetItem|$this random(callable|int|null $number = null, bool $preserveKeys = false)
     * @method BudgetItem sole(callable|null|string $key = null, $operator = null, $value = null)
     * @method BudgetItem|null get(int|null|string $key, \Closure $default = null)
     * @method BudgetItem|null first(callable|null $callback = null, \Closure $default = null)
     * @method BudgetItem|null firstWhere(callable|string $key, $operator = null, $value = null)
     * @method BudgetItem|null find($key, $default = null)
     * @method BudgetItem[] all()
     */
    class _IH_BudgetItem_C extends _BaseCollection {
        /**
         * @param int $size
         * @param bool $preserveKeys
         * @return BudgetItem[][]|Collection<_IH_BudgetItem_C>
         */
        public function chunk($size, $preserveKeys = true)
        {
            return [];
        }
    }
    
    /**
     * @method _IH_BudgetItem_QB whereId($value)
     * @method _IH_BudgetItem_QB whereBudgetId($value)
     * @method _IH_BudgetItem_QB whereName($value)
     * @method _IH_BudgetItem_QB whereCategory($value)
     * @method _IH_BudgetItem_QB whereAmount($value)
     * @method _IH_BudgetItem_QB whereNotes($value)
     * @method _IH_BudgetItem_QB whereCreatedAt($value)
     * @method _IH_BudgetItem_QB whereUpdatedAt($value)
     * @method BudgetItem create(array $attributes = [])
     * @method BudgetItem createOrFirst(array $attributes = [], array|\Closure $values = [])
     * @method BudgetItem createOrRestore($attributes = [], $values = [])
     * @method BudgetItem createQuietly(array $attributes = [])
     * @method _IH_BudgetItem_C|BudgetItem[] cursor()
     * @method BudgetItem[] eagerLoadRelations(array $models)
     * @method BudgetItem|null|_IH_BudgetItem_C|BudgetItem[] find($id, array|string $columns = ['*'])
     * @method _IH_BudgetItem_C|BudgetItem[] findMany(array|Arrayable $ids, array|string $columns = ['*'])
     * @method BudgetItem|_IH_BudgetItem_C|BudgetItem[] findOr($id, \Closure|string|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method BudgetItem|_IH_BudgetItem_C|BudgetItem[] findOrFail($id, array|string $columns = ['*'])
     * @method BudgetItem|_IH_BudgetItem_C|BudgetItem[] findOrNew($id, array|string $columns = ['*'])
     * @method BudgetItem findSole($id, array|string $columns = ['*'])
     * @method BudgetItem|null first(array|string $columns = ['*'])
     * @method BudgetItem firstOr(\Closure|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method BudgetItem firstOrCreate(array $attributes = [], array|\Closure $values = [])
     * @method BudgetItem firstOrFail(array|string $columns = ['*'])
     * @method BudgetItem firstOrNew(array $attributes = [], array $values = [])
     * @method BudgetItem|null firstWhere(array|\Closure|Expression|string $column, $operator = null, $value = null, string $boolean = 'and')
     * @method BudgetItem forceCreate(array $attributes)
     * @method BudgetItem forceCreateQuietly(array $attributes = [])
     * @method _IH_BudgetItem_C|BudgetItem[] fromQuery(string $query, array $bindings = [])
     * @method _IH_BudgetItem_C|BudgetItem[] get(array|string $columns = ['*'])
     * @method BudgetItem getModel()
     * @method BudgetItem[] getModels(array|string $columns = ['*'])
     * @method _IH_BudgetItem_C|BudgetItem[] hydrate(array $items)
     * @method BudgetItem incrementOrCreate(array $attributes, string $column = 'count', float|int $default = 1, float|int $step = 1, array $extra = [])
     * @method _IH_BudgetItem_C|BudgetItem[] lazy(int $chunkSize = 1000)
     * @method _IH_BudgetItem_C|BudgetItem[] lazyById(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method _IH_BudgetItem_C|BudgetItem[] lazyByIdDesc(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method BudgetItem make(array $attributes = [])
     * @method BudgetItem newModelInstance(array $attributes = [])
     * @method LengthAwarePaginator|BudgetItem[]|_IH_BudgetItem_C paginate(\Closure|int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null, \Closure|int|null $total = null)
     * @method BudgetItem restoreOrCreate($attributes = [], $values = [])
     * @method Paginator|BudgetItem[]|_IH_BudgetItem_C simplePaginate(int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null)
     * @method BudgetItem sole(array|string $columns = ['*'])
     * @method BudgetItem updateOrCreate(array $attributes, array $values = [])
     */
    class _IH_BudgetItem_QB extends _BaseBuilder {}
    
    /**
     * @method Budget getOrPut($key, \Closure $value)
     * @method Budget|$this shift(int $count = 1)
     * @method Budget firstOrFail(callable|string $key = null, $operator = null, $value = null)
     * @method Budget|$this pop(int $count = 1)
     * @method Budget|null pull(int|string $key, \Closure $default = null)
     * @method Budget|null last(callable|null $callback = null, \Closure $default = null)
     * @method Budget|$this random(callable|int|null $number = null, bool $preserveKeys = false)
     * @method Budget sole(callable|null|string $key = null, $operator = null, $value = null)
     * @method Budget|null get(int|null|string $key, \Closure $default = null)
     * @method Budget|null first(callable|null $callback = null, \Closure $default = null)
     * @method Budget|null firstWhere(callable|string $key, $operator = null, $value = null)
     * @method Budget|null find($key, $default = null)
     * @method Budget[] all()
     */
    class _IH_Budget_C extends _BaseCollection {
        /**
         * @param int $size
         * @param bool $preserveKeys
         * @return Budget[][]|Collection<_IH_Budget_C>
         */
        public function chunk($size, $preserveKeys = true)
        {
            return [];
        }
    }
    
    /**
     * @method _IH_Budget_QB whereId($value)
     * @method _IH_Budget_QB whereName($value)
     * @method _IH_Budget_QB whereAmount($value)
     * @method _IH_Budget_QB wherePeriod($value)
     * @method _IH_Budget_QB whereStartsAt($value)
     * @method _IH_Budget_QB whereEndsAt($value)
     * @method _IH_Budget_QB whereCreatedAt($value)
     * @method _IH_Budget_QB whereUpdatedAt($value)
     * @method Budget create(array $attributes = [])
     * @method Budget createOrFirst(array $attributes = [], array|\Closure $values = [])
     * @method Budget createOrRestore($attributes = [], $values = [])
     * @method Budget createQuietly(array $attributes = [])
     * @method _IH_Budget_C|Budget[] cursor()
     * @method Budget[] eagerLoadRelations(array $models)
     * @method Budget|null|_IH_Budget_C|Budget[] find($id, array|string $columns = ['*'])
     * @method _IH_Budget_C|Budget[] findMany(array|Arrayable $ids, array|string $columns = ['*'])
     * @method Budget|_IH_Budget_C|Budget[] findOr($id, \Closure|string|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Budget|_IH_Budget_C|Budget[] findOrFail($id, array|string $columns = ['*'])
     * @method Budget|_IH_Budget_C|Budget[] findOrNew($id, array|string $columns = ['*'])
     * @method Budget findSole($id, array|string $columns = ['*'])
     * @method Budget|null first(array|string $columns = ['*'])
     * @method Budget firstOr(\Closure|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Budget firstOrCreate(array $attributes = [], array|\Closure $values = [])
     * @method Budget firstOrFail(array|string $columns = ['*'])
     * @method Budget firstOrNew(array $attributes = [], array $values = [])
     * @method Budget|null firstWhere(array|\Closure|Expression|string $column, $operator = null, $value = null, string $boolean = 'and')
     * @method Budget forceCreate(array $attributes)
     * @method Budget forceCreateQuietly(array $attributes = [])
     * @method _IH_Budget_C|Budget[] fromQuery(string $query, array $bindings = [])
     * @method _IH_Budget_C|Budget[] get(array|string $columns = ['*'])
     * @method Budget getModel()
     * @method Budget[] getModels(array|string $columns = ['*'])
     * @method _IH_Budget_C|Budget[] hydrate(array $items)
     * @method Budget incrementOrCreate(array $attributes, string $column = 'count', float|int $default = 1, float|int $step = 1, array $extra = [])
     * @method _IH_Budget_C|Budget[] lazy(int $chunkSize = 1000)
     * @method _IH_Budget_C|Budget[] lazyById(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method _IH_Budget_C|Budget[] lazyByIdDesc(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method Budget make(array $attributes = [])
     * @method Budget newModelInstance(array $attributes = [])
     * @method LengthAwarePaginator|Budget[]|_IH_Budget_C paginate(\Closure|int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null, \Closure|int|null $total = null)
     * @method Budget restoreOrCreate($attributes = [], $values = [])
     * @method Paginator|Budget[]|_IH_Budget_C simplePaginate(int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null)
     * @method Budget sole(array|string $columns = ['*'])
     * @method Budget updateOrCreate(array $attributes, array $values = [])
     */
    class _IH_Budget_QB extends _BaseBuilder {}
    
    /**
     * @method Contract getOrPut($key, \Closure $value)
     * @method Contract|$this shift(int $count = 1)
     * @method Contract firstOrFail(callable|string $key = null, $operator = null, $value = null)
     * @method Contract|$this pop(int $count = 1)
     * @method Contract|null pull(int|string $key, \Closure $default = null)
     * @method Contract|null last(callable|null $callback = null, \Closure $default = null)
     * @method Contract|$this random(callable|int|null $number = null, bool $preserveKeys = false)
     * @method Contract sole(callable|null|string $key = null, $operator = null, $value = null)
     * @method Contract|null get(int|null|string $key, \Closure $default = null)
     * @method Contract|null first(callable|null $callback = null, \Closure $default = null)
     * @method Contract|null firstWhere(callable|string $key, $operator = null, $value = null)
     * @method Contract|null find($key, $default = null)
     * @method Contract[] all()
     */
    class _IH_Contract_C extends _BaseCollection {
        /**
         * @param int $size
         * @param bool $preserveKeys
         * @return Contract[][]|Collection<_IH_Contract_C>
         */
        public function chunk($size, $preserveKeys = true)
        {
            return [];
        }
    }
    
    /**
     * @method _IH_Contract_QB whereId($value)
     * @method _IH_Contract_QB whereEmployeeId($value)
     * @method _IH_Contract_QB whereType($value)
     * @method _IH_Contract_QB whereStartDate($value)
     * @method _IH_Contract_QB whereEndDate($value)
     * @method _IH_Contract_QB whereSalary($value)
     * @method _IH_Contract_QB whereCurrency($value)
     * @method _IH_Contract_QB whereNotes($value)
     * @method _IH_Contract_QB whereCreatedAt($value)
     * @method _IH_Contract_QB whereUpdatedAt($value)
     * @method Contract create(array $attributes = [])
     * @method Contract createOrFirst(array $attributes = [], array|\Closure $values = [])
     * @method Contract createOrRestore($attributes = [], $values = [])
     * @method Contract createQuietly(array $attributes = [])
     * @method _IH_Contract_C|Contract[] cursor()
     * @method Contract[] eagerLoadRelations(array $models)
     * @method Contract|null|_IH_Contract_C|Contract[] find($id, array|string $columns = ['*'])
     * @method _IH_Contract_C|Contract[] findMany(array|Arrayable $ids, array|string $columns = ['*'])
     * @method Contract|_IH_Contract_C|Contract[] findOr($id, \Closure|string|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Contract|_IH_Contract_C|Contract[] findOrFail($id, array|string $columns = ['*'])
     * @method Contract|_IH_Contract_C|Contract[] findOrNew($id, array|string $columns = ['*'])
     * @method Contract findSole($id, array|string $columns = ['*'])
     * @method Contract|null first(array|string $columns = ['*'])
     * @method Contract firstOr(\Closure|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Contract firstOrCreate(array $attributes = [], array|\Closure $values = [])
     * @method Contract firstOrFail(array|string $columns = ['*'])
     * @method Contract firstOrNew(array $attributes = [], array $values = [])
     * @method Contract|null firstWhere(array|\Closure|Expression|string $column, $operator = null, $value = null, string $boolean = 'and')
     * @method Contract forceCreate(array $attributes)
     * @method Contract forceCreateQuietly(array $attributes = [])
     * @method _IH_Contract_C|Contract[] fromQuery(string $query, array $bindings = [])
     * @method _IH_Contract_C|Contract[] get(array|string $columns = ['*'])
     * @method Contract getModel()
     * @method Contract[] getModels(array|string $columns = ['*'])
     * @method _IH_Contract_C|Contract[] hydrate(array $items)
     * @method Contract incrementOrCreate(array $attributes, string $column = 'count', float|int $default = 1, float|int $step = 1, array $extra = [])
     * @method _IH_Contract_C|Contract[] lazy(int $chunkSize = 1000)
     * @method _IH_Contract_C|Contract[] lazyById(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method _IH_Contract_C|Contract[] lazyByIdDesc(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method Contract make(array $attributes = [])
     * @method Contract newModelInstance(array $attributes = [])
     * @method LengthAwarePaginator|Contract[]|_IH_Contract_C paginate(\Closure|int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null, \Closure|int|null $total = null)
     * @method Contract restoreOrCreate($attributes = [], $values = [])
     * @method Paginator|Contract[]|_IH_Contract_C simplePaginate(int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null)
     * @method Contract sole(array|string $columns = ['*'])
     * @method Contract updateOrCreate(array $attributes, array $values = [])
     */
    class _IH_Contract_QB extends _BaseBuilder {}
    
    /**
     * @method Department getOrPut($key, \Closure $value)
     * @method Department|$this shift(int $count = 1)
     * @method Department firstOrFail(callable|string $key = null, $operator = null, $value = null)
     * @method Department|$this pop(int $count = 1)
     * @method Department|null pull(int|string $key, \Closure $default = null)
     * @method Department|null last(callable|null $callback = null, \Closure $default = null)
     * @method Department|$this random(callable|int|null $number = null, bool $preserveKeys = false)
     * @method Department sole(callable|null|string $key = null, $operator = null, $value = null)
     * @method Department|null get(int|null|string $key, \Closure $default = null)
     * @method Department|null first(callable|null $callback = null, \Closure $default = null)
     * @method Department|null firstWhere(callable|string $key, $operator = null, $value = null)
     * @method Department|null find($key, $default = null)
     * @method Department[] all()
     */
    class _IH_Department_C extends _BaseCollection {
        /**
         * @param int $size
         * @param bool $preserveKeys
         * @return Department[][]|Collection<_IH_Department_C>
         */
        public function chunk($size, $preserveKeys = true)
        {
            return [];
        }
    }
    
    /**
     * @method _IH_Department_QB whereId($value)
     * @method _IH_Department_QB whereOrganizationId($value)
     * @method _IH_Department_QB whereName($value)
     * @method _IH_Department_QB whereCode($value)
     * @method _IH_Department_QB whereDescription($value)
     * @method _IH_Department_QB whereCreatedAt($value)
     * @method _IH_Department_QB whereUpdatedAt($value)
     * @method Department create(array $attributes = [])
     * @method Department createOrFirst(array $attributes = [], array|\Closure $values = [])
     * @method Department createOrRestore($attributes = [], $values = [])
     * @method Department createQuietly(array $attributes = [])
     * @method _IH_Department_C|Department[] cursor()
     * @method Department[] eagerLoadRelations(array $models)
     * @method Department|null|_IH_Department_C|Department[] find($id, array|string $columns = ['*'])
     * @method _IH_Department_C|Department[] findMany(array|Arrayable $ids, array|string $columns = ['*'])
     * @method Department|_IH_Department_C|Department[] findOr($id, \Closure|string|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Department|_IH_Department_C|Department[] findOrFail($id, array|string $columns = ['*'])
     * @method Department|_IH_Department_C|Department[] findOrNew($id, array|string $columns = ['*'])
     * @method Department findSole($id, array|string $columns = ['*'])
     * @method Department|null first(array|string $columns = ['*'])
     * @method Department firstOr(\Closure|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Department firstOrCreate(array $attributes = [], array|\Closure $values = [])
     * @method Department firstOrFail(array|string $columns = ['*'])
     * @method Department firstOrNew(array $attributes = [], array $values = [])
     * @method Department|null firstWhere(array|\Closure|Expression|string $column, $operator = null, $value = null, string $boolean = 'and')
     * @method Department forceCreate(array $attributes)
     * @method Department forceCreateQuietly(array $attributes = [])
     * @method _IH_Department_C|Department[] fromQuery(string $query, array $bindings = [])
     * @method _IH_Department_C|Department[] get(array|string $columns = ['*'])
     * @method Department getModel()
     * @method Department[] getModels(array|string $columns = ['*'])
     * @method _IH_Department_C|Department[] hydrate(array $items)
     * @method Department incrementOrCreate(array $attributes, string $column = 'count', float|int $default = 1, float|int $step = 1, array $extra = [])
     * @method _IH_Department_C|Department[] lazy(int $chunkSize = 1000)
     * @method _IH_Department_C|Department[] lazyById(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method _IH_Department_C|Department[] lazyByIdDesc(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method Department make(array $attributes = [])
     * @method Department newModelInstance(array $attributes = [])
     * @method LengthAwarePaginator|Department[]|_IH_Department_C paginate(\Closure|int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null, \Closure|int|null $total = null)
     * @method Department restoreOrCreate($attributes = [], $values = [])
     * @method Paginator|Department[]|_IH_Department_C simplePaginate(int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null)
     * @method Department sole(array|string $columns = ['*'])
     * @method Department updateOrCreate(array $attributes, array $values = [])
     */
    class _IH_Department_QB extends _BaseBuilder {}
    
    /**
     * @method Desk getOrPut($key, \Closure $value)
     * @method Desk|$this shift(int $count = 1)
     * @method Desk firstOrFail(callable|string $key = null, $operator = null, $value = null)
     * @method Desk|$this pop(int $count = 1)
     * @method Desk|null pull(int|string $key, \Closure $default = null)
     * @method Desk|null last(callable|null $callback = null, \Closure $default = null)
     * @method Desk|$this random(callable|int|null $number = null, bool $preserveKeys = false)
     * @method Desk sole(callable|null|string $key = null, $operator = null, $value = null)
     * @method Desk|null get(int|null|string $key, \Closure $default = null)
     * @method Desk|null first(callable|null $callback = null, \Closure $default = null)
     * @method Desk|null firstWhere(callable|string $key, $operator = null, $value = null)
     * @method Desk|null find($key, $default = null)
     * @method Desk[] all()
     */
    class _IH_Desk_C extends _BaseCollection {
        /**
         * @param int $size
         * @param bool $preserveKeys
         * @return Desk[][]|Collection<_IH_Desk_C>
         */
        public function chunk($size, $preserveKeys = true)
        {
            return [];
        }
    }
    
    /**
     * @method _IH_Desk_QB whereId($value)
     * @method _IH_Desk_QB whereLocationId($value)
     * @method _IH_Desk_QB whereName($value)
     * @method _IH_Desk_QB whereFloor($value)
     * @method _IH_Desk_QB whereIsAvailable($value)
     * @method _IH_Desk_QB whereCreatedAt($value)
     * @method _IH_Desk_QB whereUpdatedAt($value)
     * @method Desk create(array $attributes = [])
     * @method Desk createOrFirst(array $attributes = [], array|\Closure $values = [])
     * @method Desk createOrRestore($attributes = [], $values = [])
     * @method Desk createQuietly(array $attributes = [])
     * @method _IH_Desk_C|Desk[] cursor()
     * @method Desk[] eagerLoadRelations(array $models)
     * @method Desk|null|_IH_Desk_C|Desk[] find($id, array|string $columns = ['*'])
     * @method _IH_Desk_C|Desk[] findMany(array|Arrayable $ids, array|string $columns = ['*'])
     * @method Desk|_IH_Desk_C|Desk[] findOr($id, \Closure|string|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Desk|_IH_Desk_C|Desk[] findOrFail($id, array|string $columns = ['*'])
     * @method Desk|_IH_Desk_C|Desk[] findOrNew($id, array|string $columns = ['*'])
     * @method Desk findSole($id, array|string $columns = ['*'])
     * @method Desk|null first(array|string $columns = ['*'])
     * @method Desk firstOr(\Closure|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Desk firstOrCreate(array $attributes = [], array|\Closure $values = [])
     * @method Desk firstOrFail(array|string $columns = ['*'])
     * @method Desk firstOrNew(array $attributes = [], array $values = [])
     * @method Desk|null firstWhere(array|\Closure|Expression|string $column, $operator = null, $value = null, string $boolean = 'and')
     * @method Desk forceCreate(array $attributes)
     * @method Desk forceCreateQuietly(array $attributes = [])
     * @method _IH_Desk_C|Desk[] fromQuery(string $query, array $bindings = [])
     * @method _IH_Desk_C|Desk[] get(array|string $columns = ['*'])
     * @method Desk getModel()
     * @method Desk[] getModels(array|string $columns = ['*'])
     * @method _IH_Desk_C|Desk[] hydrate(array $items)
     * @method Desk incrementOrCreate(array $attributes, string $column = 'count', float|int $default = 1, float|int $step = 1, array $extra = [])
     * @method _IH_Desk_C|Desk[] lazy(int $chunkSize = 1000)
     * @method _IH_Desk_C|Desk[] lazyById(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method _IH_Desk_C|Desk[] lazyByIdDesc(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method Desk make(array $attributes = [])
     * @method Desk newModelInstance(array $attributes = [])
     * @method LengthAwarePaginator|Desk[]|_IH_Desk_C paginate(\Closure|int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null, \Closure|int|null $total = null)
     * @method Desk restoreOrCreate($attributes = [], $values = [])
     * @method Paginator|Desk[]|_IH_Desk_C simplePaginate(int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null)
     * @method Desk sole(array|string $columns = ['*'])
     * @method Desk updateOrCreate(array $attributes, array $values = [])
     */
    class _IH_Desk_QB extends _BaseBuilder {}
    
    /**
     * @method EmployeeProject getOrPut($key, \Closure $value)
     * @method EmployeeProject|$this shift(int $count = 1)
     * @method EmployeeProject firstOrFail(callable|string $key = null, $operator = null, $value = null)
     * @method EmployeeProject|$this pop(int $count = 1)
     * @method EmployeeProject|null pull(int|string $key, \Closure $default = null)
     * @method EmployeeProject|null last(callable|null $callback = null, \Closure $default = null)
     * @method EmployeeProject|$this random(callable|int|null $number = null, bool $preserveKeys = false)
     * @method EmployeeProject sole(callable|null|string $key = null, $operator = null, $value = null)
     * @method EmployeeProject|null get(int|null|string $key, \Closure $default = null)
     * @method EmployeeProject|null first(callable|null $callback = null, \Closure $default = null)
     * @method EmployeeProject|null firstWhere(callable|string $key, $operator = null, $value = null)
     * @method EmployeeProject|null find($key, $default = null)
     * @method EmployeeProject[] all()
     */
    class _IH_EmployeeProject_C extends _BaseCollection {
        /**
         * @param int $size
         * @param bool $preserveKeys
         * @return EmployeeProject[][]|Collection<_IH_EmployeeProject_C>
         */
        public function chunk($size, $preserveKeys = true)
        {
            return [];
        }
    }
    
    /**
     * @method _IH_EmployeeProject_QB whereId($value)
     * @method _IH_EmployeeProject_QB whereEmployeeId($value)
     * @method _IH_EmployeeProject_QB whereProjectId($value)
     * @method _IH_EmployeeProject_QB whereRoleOnProject($value)
     * @method _IH_EmployeeProject_QB whereHoursAllocated($value)
     * @method _IH_EmployeeProject_QB whereJoinedAt($value)
     * @method _IH_EmployeeProject_QB whereCreatedAt($value)
     * @method _IH_EmployeeProject_QB whereUpdatedAt($value)
     * @method EmployeeProject create(array $attributes = [])
     * @method EmployeeProject createOrFirst(array $attributes = [], array|\Closure $values = [])
     * @method EmployeeProject createOrRestore($attributes = [], $values = [])
     * @method EmployeeProject createQuietly(array $attributes = [])
     * @method _IH_EmployeeProject_C|EmployeeProject[] cursor()
     * @method EmployeeProject[] eagerLoadRelations(array $models)
     * @method EmployeeProject|null|_IH_EmployeeProject_C|EmployeeProject[] find($id, array|string $columns = ['*'])
     * @method _IH_EmployeeProject_C|EmployeeProject[] findMany(array|Arrayable $ids, array|string $columns = ['*'])
     * @method EmployeeProject|_IH_EmployeeProject_C|EmployeeProject[] findOr($id, \Closure|string|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method EmployeeProject|_IH_EmployeeProject_C|EmployeeProject[] findOrFail($id, array|string $columns = ['*'])
     * @method EmployeeProject|_IH_EmployeeProject_C|EmployeeProject[] findOrNew($id, array|string $columns = ['*'])
     * @method EmployeeProject findSole($id, array|string $columns = ['*'])
     * @method EmployeeProject|null first(array|string $columns = ['*'])
     * @method EmployeeProject firstOr(\Closure|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method EmployeeProject firstOrCreate(array $attributes = [], array|\Closure $values = [])
     * @method EmployeeProject firstOrFail(array|string $columns = ['*'])
     * @method EmployeeProject firstOrNew(array $attributes = [], array $values = [])
     * @method EmployeeProject|null firstWhere(array|\Closure|Expression|string $column, $operator = null, $value = null, string $boolean = 'and')
     * @method EmployeeProject forceCreate(array $attributes)
     * @method EmployeeProject forceCreateQuietly(array $attributes = [])
     * @method _IH_EmployeeProject_C|EmployeeProject[] fromQuery(string $query, array $bindings = [])
     * @method _IH_EmployeeProject_C|EmployeeProject[] get(array|string $columns = ['*'])
     * @method EmployeeProject getModel()
     * @method EmployeeProject[] getModels(array|string $columns = ['*'])
     * @method _IH_EmployeeProject_C|EmployeeProject[] hydrate(array $items)
     * @method EmployeeProject incrementOrCreate(array $attributes, string $column = 'count', float|int $default = 1, float|int $step = 1, array $extra = [])
     * @method _IH_EmployeeProject_C|EmployeeProject[] lazy(int $chunkSize = 1000)
     * @method _IH_EmployeeProject_C|EmployeeProject[] lazyById(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method _IH_EmployeeProject_C|EmployeeProject[] lazyByIdDesc(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method EmployeeProject make(array $attributes = [])
     * @method EmployeeProject newModelInstance(array $attributes = [])
     * @method LengthAwarePaginator|EmployeeProject[]|_IH_EmployeeProject_C paginate(\Closure|int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null, \Closure|int|null $total = null)
     * @method EmployeeProject restoreOrCreate($attributes = [], $values = [])
     * @method Paginator|EmployeeProject[]|_IH_EmployeeProject_C simplePaginate(int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null)
     * @method EmployeeProject sole(array|string $columns = ['*'])
     * @method EmployeeProject updateOrCreate(array $attributes, array $values = [])
     */
    class _IH_EmployeeProject_QB extends _BaseBuilder {}
    
    /**
     * @method Employee getOrPut($key, \Closure $value)
     * @method Employee|$this shift(int $count = 1)
     * @method Employee firstOrFail(callable|string $key = null, $operator = null, $value = null)
     * @method Employee|$this pop(int $count = 1)
     * @method Employee|null pull(int|string $key, \Closure $default = null)
     * @method Employee|null last(callable|null $callback = null, \Closure $default = null)
     * @method Employee|$this random(callable|int|null $number = null, bool $preserveKeys = false)
     * @method Employee sole(callable|null|string $key = null, $operator = null, $value = null)
     * @method Employee|null get(int|null|string $key, \Closure $default = null)
     * @method Employee|null first(callable|null $callback = null, \Closure $default = null)
     * @method Employee|null firstWhere(callable|string $key, $operator = null, $value = null)
     * @method Employee|null find($key, $default = null)
     * @method Employee[] all()
     */
    class _IH_Employee_C extends _BaseCollection {
        /**
         * @param int $size
         * @param bool $preserveKeys
         * @return Employee[][]|Collection<_IH_Employee_C>
         */
        public function chunk($size, $preserveKeys = true)
        {
            return [];
        }
    }
    
    /**
     * @method _IH_Employee_QB whereId($value)
     * @method _IH_Employee_QB whereTeamId($value)
     * @method _IH_Employee_QB whereManagerId($value)
     * @method _IH_Employee_QB whereFirstName($value)
     * @method _IH_Employee_QB whereLastName($value)
     * @method _IH_Employee_QB whereEmail($value)
     * @method _IH_Employee_QB wherePhone($value)
     * @method _IH_Employee_QB whereJobTitle($value)
     * @method _IH_Employee_QB whereHiredAt($value)
     * @method _IH_Employee_QB whereStatus($value)
     * @method _IH_Employee_QB whereCreatedAt($value)
     * @method _IH_Employee_QB whereUpdatedAt($value)
     * @method Employee create(array $attributes = [])
     * @method Employee createOrFirst(array $attributes = [], array|\Closure $values = [])
     * @method Employee createOrRestore($attributes = [], $values = [])
     * @method Employee createQuietly(array $attributes = [])
     * @method _IH_Employee_C|Employee[] cursor()
     * @method Employee[] eagerLoadRelations(array $models)
     * @method Employee|null|_IH_Employee_C|Employee[] find($id, array|string $columns = ['*'])
     * @method _IH_Employee_C|Employee[] findMany(array|Arrayable $ids, array|string $columns = ['*'])
     * @method Employee|_IH_Employee_C|Employee[] findOr($id, \Closure|string|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Employee|_IH_Employee_C|Employee[] findOrFail($id, array|string $columns = ['*'])
     * @method Employee|_IH_Employee_C|Employee[] findOrNew($id, array|string $columns = ['*'])
     * @method Employee findSole($id, array|string $columns = ['*'])
     * @method Employee|null first(array|string $columns = ['*'])
     * @method Employee firstOr(\Closure|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Employee firstOrCreate(array $attributes = [], array|\Closure $values = [])
     * @method Employee firstOrFail(array|string $columns = ['*'])
     * @method Employee firstOrNew(array $attributes = [], array $values = [])
     * @method Employee|null firstWhere(array|\Closure|Expression|string $column, $operator = null, $value = null, string $boolean = 'and')
     * @method Employee forceCreate(array $attributes)
     * @method Employee forceCreateQuietly(array $attributes = [])
     * @method _IH_Employee_C|Employee[] fromQuery(string $query, array $bindings = [])
     * @method _IH_Employee_C|Employee[] get(array|string $columns = ['*'])
     * @method Employee getModel()
     * @method Employee[] getModels(array|string $columns = ['*'])
     * @method _IH_Employee_C|Employee[] hydrate(array $items)
     * @method Employee incrementOrCreate(array $attributes, string $column = 'count', float|int $default = 1, float|int $step = 1, array $extra = [])
     * @method _IH_Employee_C|Employee[] lazy(int $chunkSize = 1000)
     * @method _IH_Employee_C|Employee[] lazyById(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method _IH_Employee_C|Employee[] lazyByIdDesc(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method Employee make(array $attributes = [])
     * @method Employee newModelInstance(array $attributes = [])
     * @method LengthAwarePaginator|Employee[]|_IH_Employee_C paginate(\Closure|int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null, \Closure|int|null $total = null)
     * @method Employee restoreOrCreate($attributes = [], $values = [])
     * @method Paginator|Employee[]|_IH_Employee_C simplePaginate(int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null)
     * @method Employee sole(array|string $columns = ['*'])
     * @method Employee updateOrCreate(array $attributes, array $values = [])
     */
    class _IH_Employee_QB extends _BaseBuilder {}
    
    /**
     * @method Equipment getOrPut($key, \Closure $value)
     * @method Equipment|$this shift(int $count = 1)
     * @method Equipment firstOrFail(callable|string $key = null, $operator = null, $value = null)
     * @method Equipment|$this pop(int $count = 1)
     * @method Equipment|null pull(int|string $key, \Closure $default = null)
     * @method Equipment|null last(callable|null $callback = null, \Closure $default = null)
     * @method Equipment|$this random(callable|int|null $number = null, bool $preserveKeys = false)
     * @method Equipment sole(callable|null|string $key = null, $operator = null, $value = null)
     * @method Equipment|null get(int|null|string $key, \Closure $default = null)
     * @method Equipment|null first(callable|null $callback = null, \Closure $default = null)
     * @method Equipment|null firstWhere(callable|string $key, $operator = null, $value = null)
     * @method Equipment|null find($key, $default = null)
     * @method Equipment[] all()
     */
    class _IH_Equipment_C extends _BaseCollection {
        /**
         * @param int $size
         * @param bool $preserveKeys
         * @return Equipment[][]|Collection<_IH_Equipment_C>
         */
        public function chunk($size, $preserveKeys = true)
        {
            return [];
        }
    }
    
    /**
     * @method _IH_Equipment_QB whereId($value)
     * @method _IH_Equipment_QB whereName($value)
     * @method _IH_Equipment_QB whereSerialNumber($value)
     * @method _IH_Equipment_QB whereCategory($value)
     * @method _IH_Equipment_QB whereStatus($value)
     * @method _IH_Equipment_QB whereAssignableId($value)
     * @method _IH_Equipment_QB whereAssignableType($value)
     * @method _IH_Equipment_QB wherePurchasedAt($value)
     * @method _IH_Equipment_QB wherePurchasePrice($value)
     * @method _IH_Equipment_QB whereCreatedAt($value)
     * @method _IH_Equipment_QB whereUpdatedAt($value)
     * @method Equipment create(array $attributes = [])
     * @method Equipment createOrFirst(array $attributes = [], array|\Closure $values = [])
     * @method Equipment createOrRestore($attributes = [], $values = [])
     * @method Equipment createQuietly(array $attributes = [])
     * @method _IH_Equipment_C|Equipment[] cursor()
     * @method Equipment[] eagerLoadRelations(array $models)
     * @method Equipment|null|_IH_Equipment_C|Equipment[] find($id, array|string $columns = ['*'])
     * @method _IH_Equipment_C|Equipment[] findMany(array|Arrayable $ids, array|string $columns = ['*'])
     * @method Equipment|_IH_Equipment_C|Equipment[] findOr($id, \Closure|string|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Equipment|_IH_Equipment_C|Equipment[] findOrFail($id, array|string $columns = ['*'])
     * @method Equipment|_IH_Equipment_C|Equipment[] findOrNew($id, array|string $columns = ['*'])
     * @method Equipment findSole($id, array|string $columns = ['*'])
     * @method Equipment|null first(array|string $columns = ['*'])
     * @method Equipment firstOr(\Closure|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Equipment firstOrCreate(array $attributes = [], array|\Closure $values = [])
     * @method Equipment firstOrFail(array|string $columns = ['*'])
     * @method Equipment firstOrNew(array $attributes = [], array $values = [])
     * @method Equipment|null firstWhere(array|\Closure|Expression|string $column, $operator = null, $value = null, string $boolean = 'and')
     * @method Equipment forceCreate(array $attributes)
     * @method Equipment forceCreateQuietly(array $attributes = [])
     * @method _IH_Equipment_C|Equipment[] fromQuery(string $query, array $bindings = [])
     * @method _IH_Equipment_C|Equipment[] get(array|string $columns = ['*'])
     * @method Equipment getModel()
     * @method Equipment[] getModels(array|string $columns = ['*'])
     * @method _IH_Equipment_C|Equipment[] hydrate(array $items)
     * @method Equipment incrementOrCreate(array $attributes, string $column = 'count', float|int $default = 1, float|int $step = 1, array $extra = [])
     * @method _IH_Equipment_C|Equipment[] lazy(int $chunkSize = 1000)
     * @method _IH_Equipment_C|Equipment[] lazyById(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method _IH_Equipment_C|Equipment[] lazyByIdDesc(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method Equipment make(array $attributes = [])
     * @method Equipment newModelInstance(array $attributes = [])
     * @method LengthAwarePaginator|Equipment[]|_IH_Equipment_C paginate(\Closure|int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null, \Closure|int|null $total = null)
     * @method Equipment restoreOrCreate($attributes = [], $values = [])
     * @method Paginator|Equipment[]|_IH_Equipment_C simplePaginate(int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null)
     * @method Equipment sole(array|string $columns = ['*'])
     * @method Equipment updateOrCreate(array $attributes, array $values = [])
     */
    class _IH_Equipment_QB extends _BaseBuilder {}
    
    /**
     * @method Expense getOrPut($key, \Closure $value)
     * @method Expense|$this shift(int $count = 1)
     * @method Expense firstOrFail(callable|string $key = null, $operator = null, $value = null)
     * @method Expense|$this pop(int $count = 1)
     * @method Expense|null pull(int|string $key, \Closure $default = null)
     * @method Expense|null last(callable|null $callback = null, \Closure $default = null)
     * @method Expense|$this random(callable|int|null $number = null, bool $preserveKeys = false)
     * @method Expense sole(callable|null|string $key = null, $operator = null, $value = null)
     * @method Expense|null get(int|null|string $key, \Closure $default = null)
     * @method Expense|null first(callable|null $callback = null, \Closure $default = null)
     * @method Expense|null firstWhere(callable|string $key, $operator = null, $value = null)
     * @method Expense|null find($key, $default = null)
     * @method Expense[] all()
     */
    class _IH_Expense_C extends _BaseCollection {
        /**
         * @param int $size
         * @param bool $preserveKeys
         * @return Expense[][]|Collection<_IH_Expense_C>
         */
        public function chunk($size, $preserveKeys = true)
        {
            return [];
        }
    }
    
    /**
     * @method _IH_Expense_QB whereId($value)
     * @method _IH_Expense_QB whereBudgetId($value)
     * @method _IH_Expense_QB whereDescription($value)
     * @method _IH_Expense_QB whereAmount($value)
     * @method _IH_Expense_QB whereIncurredAt($value)
     * @method _IH_Expense_QB whereReceiptUrl($value)
     * @method _IH_Expense_QB whereCreatedAt($value)
     * @method _IH_Expense_QB whereUpdatedAt($value)
     * @method Expense create(array $attributes = [])
     * @method Expense createOrFirst(array $attributes = [], array|\Closure $values = [])
     * @method Expense createOrRestore($attributes = [], $values = [])
     * @method Expense createQuietly(array $attributes = [])
     * @method _IH_Expense_C|Expense[] cursor()
     * @method Expense[] eagerLoadRelations(array $models)
     * @method Expense|null|_IH_Expense_C|Expense[] find($id, array|string $columns = ['*'])
     * @method _IH_Expense_C|Expense[] findMany(array|Arrayable $ids, array|string $columns = ['*'])
     * @method Expense|_IH_Expense_C|Expense[] findOr($id, \Closure|string|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Expense|_IH_Expense_C|Expense[] findOrFail($id, array|string $columns = ['*'])
     * @method Expense|_IH_Expense_C|Expense[] findOrNew($id, array|string $columns = ['*'])
     * @method Expense findSole($id, array|string $columns = ['*'])
     * @method Expense|null first(array|string $columns = ['*'])
     * @method Expense firstOr(\Closure|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Expense firstOrCreate(array $attributes = [], array|\Closure $values = [])
     * @method Expense firstOrFail(array|string $columns = ['*'])
     * @method Expense firstOrNew(array $attributes = [], array $values = [])
     * @method Expense|null firstWhere(array|\Closure|Expression|string $column, $operator = null, $value = null, string $boolean = 'and')
     * @method Expense forceCreate(array $attributes)
     * @method Expense forceCreateQuietly(array $attributes = [])
     * @method _IH_Expense_C|Expense[] fromQuery(string $query, array $bindings = [])
     * @method _IH_Expense_C|Expense[] get(array|string $columns = ['*'])
     * @method Expense getModel()
     * @method Expense[] getModels(array|string $columns = ['*'])
     * @method _IH_Expense_C|Expense[] hydrate(array $items)
     * @method Expense incrementOrCreate(array $attributes, string $column = 'count', float|int $default = 1, float|int $step = 1, array $extra = [])
     * @method _IH_Expense_C|Expense[] lazy(int $chunkSize = 1000)
     * @method _IH_Expense_C|Expense[] lazyById(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method _IH_Expense_C|Expense[] lazyByIdDesc(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method Expense make(array $attributes = [])
     * @method Expense newModelInstance(array $attributes = [])
     * @method LengthAwarePaginator|Expense[]|_IH_Expense_C paginate(\Closure|int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null, \Closure|int|null $total = null)
     * @method Expense restoreOrCreate($attributes = [], $values = [])
     * @method Paginator|Expense[]|_IH_Expense_C simplePaginate(int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null)
     * @method Expense sole(array|string $columns = ['*'])
     * @method Expense updateOrCreate(array $attributes, array $values = [])
     */
    class _IH_Expense_QB extends _BaseBuilder {}
    
    /**
     * @method LeaveRequest getOrPut($key, \Closure $value)
     * @method LeaveRequest|$this shift(int $count = 1)
     * @method LeaveRequest firstOrFail(callable|string $key = null, $operator = null, $value = null)
     * @method LeaveRequest|$this pop(int $count = 1)
     * @method LeaveRequest|null pull(int|string $key, \Closure $default = null)
     * @method LeaveRequest|null last(callable|null $callback = null, \Closure $default = null)
     * @method LeaveRequest|$this random(callable|int|null $number = null, bool $preserveKeys = false)
     * @method LeaveRequest sole(callable|null|string $key = null, $operator = null, $value = null)
     * @method LeaveRequest|null get(int|null|string $key, \Closure $default = null)
     * @method LeaveRequest|null first(callable|null $callback = null, \Closure $default = null)
     * @method LeaveRequest|null firstWhere(callable|string $key, $operator = null, $value = null)
     * @method LeaveRequest|null find($key, $default = null)
     * @method LeaveRequest[] all()
     */
    class _IH_LeaveRequest_C extends _BaseCollection {
        /**
         * @param int $size
         * @param bool $preserveKeys
         * @return LeaveRequest[][]|Collection<_IH_LeaveRequest_C>
         */
        public function chunk($size, $preserveKeys = true)
        {
            return [];
        }
    }
    
    /**
     * @method _IH_LeaveRequest_QB whereId($value)
     * @method _IH_LeaveRequest_QB whereEmployeeId($value)
     * @method _IH_LeaveRequest_QB whereType($value)
     * @method _IH_LeaveRequest_QB whereStartsAt($value)
     * @method _IH_LeaveRequest_QB whereEndsAt($value)
     * @method _IH_LeaveRequest_QB whereReason($value)
     * @method _IH_LeaveRequest_QB whereStatus($value)
     * @method _IH_LeaveRequest_QB whereCreatedAt($value)
     * @method _IH_LeaveRequest_QB whereUpdatedAt($value)
     * @method LeaveRequest create(array $attributes = [])
     * @method LeaveRequest createOrFirst(array $attributes = [], array|\Closure $values = [])
     * @method LeaveRequest createOrRestore($attributes = [], $values = [])
     * @method LeaveRequest createQuietly(array $attributes = [])
     * @method _IH_LeaveRequest_C|LeaveRequest[] cursor()
     * @method LeaveRequest[] eagerLoadRelations(array $models)
     * @method LeaveRequest|null|_IH_LeaveRequest_C|LeaveRequest[] find($id, array|string $columns = ['*'])
     * @method _IH_LeaveRequest_C|LeaveRequest[] findMany(array|Arrayable $ids, array|string $columns = ['*'])
     * @method LeaveRequest|_IH_LeaveRequest_C|LeaveRequest[] findOr($id, \Closure|string|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method LeaveRequest|_IH_LeaveRequest_C|LeaveRequest[] findOrFail($id, array|string $columns = ['*'])
     * @method LeaveRequest|_IH_LeaveRequest_C|LeaveRequest[] findOrNew($id, array|string $columns = ['*'])
     * @method LeaveRequest findSole($id, array|string $columns = ['*'])
     * @method LeaveRequest|null first(array|string $columns = ['*'])
     * @method LeaveRequest firstOr(\Closure|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method LeaveRequest firstOrCreate(array $attributes = [], array|\Closure $values = [])
     * @method LeaveRequest firstOrFail(array|string $columns = ['*'])
     * @method LeaveRequest firstOrNew(array $attributes = [], array $values = [])
     * @method LeaveRequest|null firstWhere(array|\Closure|Expression|string $column, $operator = null, $value = null, string $boolean = 'and')
     * @method LeaveRequest forceCreate(array $attributes)
     * @method LeaveRequest forceCreateQuietly(array $attributes = [])
     * @method _IH_LeaveRequest_C|LeaveRequest[] fromQuery(string $query, array $bindings = [])
     * @method _IH_LeaveRequest_C|LeaveRequest[] get(array|string $columns = ['*'])
     * @method LeaveRequest getModel()
     * @method LeaveRequest[] getModels(array|string $columns = ['*'])
     * @method _IH_LeaveRequest_C|LeaveRequest[] hydrate(array $items)
     * @method LeaveRequest incrementOrCreate(array $attributes, string $column = 'count', float|int $default = 1, float|int $step = 1, array $extra = [])
     * @method _IH_LeaveRequest_C|LeaveRequest[] lazy(int $chunkSize = 1000)
     * @method _IH_LeaveRequest_C|LeaveRequest[] lazyById(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method _IH_LeaveRequest_C|LeaveRequest[] lazyByIdDesc(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method LeaveRequest make(array $attributes = [])
     * @method LeaveRequest newModelInstance(array $attributes = [])
     * @method LengthAwarePaginator|LeaveRequest[]|_IH_LeaveRequest_C paginate(\Closure|int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null, \Closure|int|null $total = null)
     * @method LeaveRequest restoreOrCreate($attributes = [], $values = [])
     * @method Paginator|LeaveRequest[]|_IH_LeaveRequest_C simplePaginate(int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null)
     * @method LeaveRequest sole(array|string $columns = ['*'])
     * @method LeaveRequest updateOrCreate(array $attributes, array $values = [])
     */
    class _IH_LeaveRequest_QB extends _BaseBuilder {}
    
    /**
     * @method Location getOrPut($key, \Closure $value)
     * @method Location|$this shift(int $count = 1)
     * @method Location firstOrFail(callable|string $key = null, $operator = null, $value = null)
     * @method Location|$this pop(int $count = 1)
     * @method Location|null pull(int|string $key, \Closure $default = null)
     * @method Location|null last(callable|null $callback = null, \Closure $default = null)
     * @method Location|$this random(callable|int|null $number = null, bool $preserveKeys = false)
     * @method Location sole(callable|null|string $key = null, $operator = null, $value = null)
     * @method Location|null get(int|null|string $key, \Closure $default = null)
     * @method Location|null first(callable|null $callback = null, \Closure $default = null)
     * @method Location|null firstWhere(callable|string $key, $operator = null, $value = null)
     * @method Location|null find($key, $default = null)
     * @method Location[] all()
     */
    class _IH_Location_C extends _BaseCollection {
        /**
         * @param int $size
         * @param bool $preserveKeys
         * @return Location[][]|Collection<_IH_Location_C>
         */
        public function chunk($size, $preserveKeys = true)
        {
            return [];
        }
    }
    
    /**
     * @method _IH_Location_QB whereId($value)
     * @method _IH_Location_QB whereOrganizationId($value)
     * @method _IH_Location_QB whereName($value)
     * @method _IH_Location_QB whereCity($value)
     * @method _IH_Location_QB whereCountry($value)
     * @method _IH_Location_QB whereAddress($value)
     * @method _IH_Location_QB whereIsHeadquarters($value)
     * @method _IH_Location_QB whereCreatedAt($value)
     * @method _IH_Location_QB whereUpdatedAt($value)
     * @method Location create(array $attributes = [])
     * @method Location createOrFirst(array $attributes = [], array|\Closure $values = [])
     * @method Location createOrRestore($attributes = [], $values = [])
     * @method Location createQuietly(array $attributes = [])
     * @method _IH_Location_C|Location[] cursor()
     * @method Location[] eagerLoadRelations(array $models)
     * @method Location|null|_IH_Location_C|Location[] find($id, array|string $columns = ['*'])
     * @method _IH_Location_C|Location[] findMany(array|Arrayable $ids, array|string $columns = ['*'])
     * @method Location|_IH_Location_C|Location[] findOr($id, \Closure|string|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Location|_IH_Location_C|Location[] findOrFail($id, array|string $columns = ['*'])
     * @method Location|_IH_Location_C|Location[] findOrNew($id, array|string $columns = ['*'])
     * @method Location findSole($id, array|string $columns = ['*'])
     * @method Location|null first(array|string $columns = ['*'])
     * @method Location firstOr(\Closure|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Location firstOrCreate(array $attributes = [], array|\Closure $values = [])
     * @method Location firstOrFail(array|string $columns = ['*'])
     * @method Location firstOrNew(array $attributes = [], array $values = [])
     * @method Location|null firstWhere(array|\Closure|Expression|string $column, $operator = null, $value = null, string $boolean = 'and')
     * @method Location forceCreate(array $attributes)
     * @method Location forceCreateQuietly(array $attributes = [])
     * @method _IH_Location_C|Location[] fromQuery(string $query, array $bindings = [])
     * @method _IH_Location_C|Location[] get(array|string $columns = ['*'])
     * @method Location getModel()
     * @method Location[] getModels(array|string $columns = ['*'])
     * @method _IH_Location_C|Location[] hydrate(array $items)
     * @method Location incrementOrCreate(array $attributes, string $column = 'count', float|int $default = 1, float|int $step = 1, array $extra = [])
     * @method _IH_Location_C|Location[] lazy(int $chunkSize = 1000)
     * @method _IH_Location_C|Location[] lazyById(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method _IH_Location_C|Location[] lazyByIdDesc(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method Location make(array $attributes = [])
     * @method Location newModelInstance(array $attributes = [])
     * @method LengthAwarePaginator|Location[]|_IH_Location_C paginate(\Closure|int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null, \Closure|int|null $total = null)
     * @method Location restoreOrCreate($attributes = [], $values = [])
     * @method Paginator|Location[]|_IH_Location_C simplePaginate(int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null)
     * @method Location sole(array|string $columns = ['*'])
     * @method Location updateOrCreate(array $attributes, array $values = [])
     */
    class _IH_Location_QB extends _BaseBuilder {}
    
    /**
     * @method Organization getOrPut($key, \Closure $value)
     * @method Organization|$this shift(int $count = 1)
     * @method Organization firstOrFail(callable|string $key = null, $operator = null, $value = null)
     * @method Organization|$this pop(int $count = 1)
     * @method Organization|null pull(int|string $key, \Closure $default = null)
     * @method Organization|null last(callable|null $callback = null, \Closure $default = null)
     * @method Organization|$this random(callable|int|null $number = null, bool $preserveKeys = false)
     * @method Organization sole(callable|null|string $key = null, $operator = null, $value = null)
     * @method Organization|null get(int|null|string $key, \Closure $default = null)
     * @method Organization|null first(callable|null $callback = null, \Closure $default = null)
     * @method Organization|null firstWhere(callable|string $key, $operator = null, $value = null)
     * @method Organization|null find($key, $default = null)
     * @method Organization[] all()
     */
    class _IH_Organization_C extends _BaseCollection {
        /**
         * @param int $size
         * @param bool $preserveKeys
         * @return Organization[][]|Collection<_IH_Organization_C>
         */
        public function chunk($size, $preserveKeys = true)
        {
            return [];
        }
    }
    
    /**
     * @method _IH_Organization_QB whereId($value)
     * @method _IH_Organization_QB whereName($value)
     * @method _IH_Organization_QB whereSlug($value)
     * @method _IH_Organization_QB whereIndustry($value)
     * @method _IH_Organization_QB whereWebsite($value)
     * @method _IH_Organization_QB whereDescription($value)
     * @method _IH_Organization_QB whereIsActive($value)
     * @method _IH_Organization_QB whereCreatedAt($value)
     * @method _IH_Organization_QB whereUpdatedAt($value)
     * @method Organization create(array $attributes = [])
     * @method Organization createOrFirst(array $attributes = [], array|\Closure $values = [])
     * @method Organization createOrRestore($attributes = [], $values = [])
     * @method Organization createQuietly(array $attributes = [])
     * @method _IH_Organization_C|Organization[] cursor()
     * @method Organization[] eagerLoadRelations(array $models)
     * @method Organization|null|_IH_Organization_C|Organization[] find($id, array|string $columns = ['*'])
     * @method _IH_Organization_C|Organization[] findMany(array|Arrayable $ids, array|string $columns = ['*'])
     * @method Organization|_IH_Organization_C|Organization[] findOr($id, \Closure|string|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Organization|_IH_Organization_C|Organization[] findOrFail($id, array|string $columns = ['*'])
     * @method Organization|_IH_Organization_C|Organization[] findOrNew($id, array|string $columns = ['*'])
     * @method Organization findSole($id, array|string $columns = ['*'])
     * @method Organization|null first(array|string $columns = ['*'])
     * @method Organization firstOr(\Closure|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Organization firstOrCreate(array $attributes = [], array|\Closure $values = [])
     * @method Organization firstOrFail(array|string $columns = ['*'])
     * @method Organization firstOrNew(array $attributes = [], array $values = [])
     * @method Organization|null firstWhere(array|\Closure|Expression|string $column, $operator = null, $value = null, string $boolean = 'and')
     * @method Organization forceCreate(array $attributes)
     * @method Organization forceCreateQuietly(array $attributes = [])
     * @method _IH_Organization_C|Organization[] fromQuery(string $query, array $bindings = [])
     * @method _IH_Organization_C|Organization[] get(array|string $columns = ['*'])
     * @method Organization getModel()
     * @method Organization[] getModels(array|string $columns = ['*'])
     * @method _IH_Organization_C|Organization[] hydrate(array $items)
     * @method Organization incrementOrCreate(array $attributes, string $column = 'count', float|int $default = 1, float|int $step = 1, array $extra = [])
     * @method _IH_Organization_C|Organization[] lazy(int $chunkSize = 1000)
     * @method _IH_Organization_C|Organization[] lazyById(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method _IH_Organization_C|Organization[] lazyByIdDesc(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method Organization make(array $attributes = [])
     * @method Organization newModelInstance(array $attributes = [])
     * @method LengthAwarePaginator|Organization[]|_IH_Organization_C paginate(\Closure|int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null, \Closure|int|null $total = null)
     * @method Organization restoreOrCreate($attributes = [], $values = [])
     * @method Paginator|Organization[]|_IH_Organization_C simplePaginate(int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null)
     * @method Organization sole(array|string $columns = ['*'])
     * @method Organization updateOrCreate(array $attributes, array $values = [])
     */
    class _IH_Organization_QB extends _BaseBuilder {}
    
    /**
     * @method Policy getOrPut($key, \Closure $value)
     * @method Policy|$this shift(int $count = 1)
     * @method Policy firstOrFail(callable|string $key = null, $operator = null, $value = null)
     * @method Policy|$this pop(int $count = 1)
     * @method Policy|null pull(int|string $key, \Closure $default = null)
     * @method Policy|null last(callable|null $callback = null, \Closure $default = null)
     * @method Policy|$this random(callable|int|null $number = null, bool $preserveKeys = false)
     * @method Policy sole(callable|null|string $key = null, $operator = null, $value = null)
     * @method Policy|null get(int|null|string $key, \Closure $default = null)
     * @method Policy|null first(callable|null $callback = null, \Closure $default = null)
     * @method Policy|null firstWhere(callable|string $key, $operator = null, $value = null)
     * @method Policy|null find($key, $default = null)
     * @method Policy[] all()
     */
    class _IH_Policy_C extends _BaseCollection {
        /**
         * @param int $size
         * @param bool $preserveKeys
         * @return Policy[][]|Collection<_IH_Policy_C>
         */
        public function chunk($size, $preserveKeys = true)
        {
            return [];
        }
    }
    
    /**
     * @method _IH_Policy_QB whereId($value)
     * @method _IH_Policy_QB whereOrganizationId($value)
     * @method _IH_Policy_QB whereTitle($value)
     * @method _IH_Policy_QB whereCategory($value)
     * @method _IH_Policy_QB whereContent($value)
     * @method _IH_Policy_QB whereEffectiveDate($value)
     * @method _IH_Policy_QB whereCreatedAt($value)
     * @method _IH_Policy_QB whereUpdatedAt($value)
     * @method Policy create(array $attributes = [])
     * @method Policy createOrFirst(array $attributes = [], array|\Closure $values = [])
     * @method Policy createOrRestore($attributes = [], $values = [])
     * @method Policy createQuietly(array $attributes = [])
     * @method _IH_Policy_C|Policy[] cursor()
     * @method Policy[] eagerLoadRelations(array $models)
     * @method Policy|null|_IH_Policy_C|Policy[] find($id, array|string $columns = ['*'])
     * @method _IH_Policy_C|Policy[] findMany(array|Arrayable $ids, array|string $columns = ['*'])
     * @method Policy|_IH_Policy_C|Policy[] findOr($id, \Closure|string|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Policy|_IH_Policy_C|Policy[] findOrFail($id, array|string $columns = ['*'])
     * @method Policy|_IH_Policy_C|Policy[] findOrNew($id, array|string $columns = ['*'])
     * @method Policy findSole($id, array|string $columns = ['*'])
     * @method Policy|null first(array|string $columns = ['*'])
     * @method Policy firstOr(\Closure|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Policy firstOrCreate(array $attributes = [], array|\Closure $values = [])
     * @method Policy firstOrFail(array|string $columns = ['*'])
     * @method Policy firstOrNew(array $attributes = [], array $values = [])
     * @method Policy|null firstWhere(array|\Closure|Expression|string $column, $operator = null, $value = null, string $boolean = 'and')
     * @method Policy forceCreate(array $attributes)
     * @method Policy forceCreateQuietly(array $attributes = [])
     * @method _IH_Policy_C|Policy[] fromQuery(string $query, array $bindings = [])
     * @method _IH_Policy_C|Policy[] get(array|string $columns = ['*'])
     * @method Policy getModel()
     * @method Policy[] getModels(array|string $columns = ['*'])
     * @method _IH_Policy_C|Policy[] hydrate(array $items)
     * @method Policy incrementOrCreate(array $attributes, string $column = 'count', float|int $default = 1, float|int $step = 1, array $extra = [])
     * @method _IH_Policy_C|Policy[] lazy(int $chunkSize = 1000)
     * @method _IH_Policy_C|Policy[] lazyById(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method _IH_Policy_C|Policy[] lazyByIdDesc(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method Policy make(array $attributes = [])
     * @method Policy newModelInstance(array $attributes = [])
     * @method LengthAwarePaginator|Policy[]|_IH_Policy_C paginate(\Closure|int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null, \Closure|int|null $total = null)
     * @method Policy restoreOrCreate($attributes = [], $values = [])
     * @method Paginator|Policy[]|_IH_Policy_C simplePaginate(int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null)
     * @method Policy sole(array|string $columns = ['*'])
     * @method Policy updateOrCreate(array $attributes, array $values = [])
     */
    class _IH_Policy_QB extends _BaseBuilder {}
    
    /**
     * @method Project getOrPut($key, \Closure $value)
     * @method Project|$this shift(int $count = 1)
     * @method Project firstOrFail(callable|string $key = null, $operator = null, $value = null)
     * @method Project|$this pop(int $count = 1)
     * @method Project|null pull(int|string $key, \Closure $default = null)
     * @method Project|null last(callable|null $callback = null, \Closure $default = null)
     * @method Project|$this random(callable|int|null $number = null, bool $preserveKeys = false)
     * @method Project sole(callable|null|string $key = null, $operator = null, $value = null)
     * @method Project|null get(int|null|string $key, \Closure $default = null)
     * @method Project|null first(callable|null $callback = null, \Closure $default = null)
     * @method Project|null firstWhere(callable|string $key, $operator = null, $value = null)
     * @method Project|null find($key, $default = null)
     * @method Project[] all()
     */
    class _IH_Project_C extends _BaseCollection {
        /**
         * @param int $size
         * @param bool $preserveKeys
         * @return Project[][]|Collection<_IH_Project_C>
         */
        public function chunk($size, $preserveKeys = true)
        {
            return [];
        }
    }
    
    /**
     * @method _IH_Project_QB whereId($value)
     * @method _IH_Project_QB whereName($value)
     * @method _IH_Project_QB whereCode($value)
     * @method _IH_Project_QB whereDescription($value)
     * @method _IH_Project_QB whereStatus($value)
     * @method _IH_Project_QB whereStartsAt($value)
     * @method _IH_Project_QB whereEndsAt($value)
     * @method _IH_Project_QB whereBudget($value)
     * @method _IH_Project_QB whereCreatedAt($value)
     * @method _IH_Project_QB whereUpdatedAt($value)
     * @method Project create(array $attributes = [])
     * @method Project createOrFirst(array $attributes = [], array|\Closure $values = [])
     * @method Project createOrRestore($attributes = [], $values = [])
     * @method Project createQuietly(array $attributes = [])
     * @method _IH_Project_C|Project[] cursor()
     * @method Project[] eagerLoadRelations(array $models)
     * @method Project|null|_IH_Project_C|Project[] find($id, array|string $columns = ['*'])
     * @method _IH_Project_C|Project[] findMany(array|Arrayable $ids, array|string $columns = ['*'])
     * @method Project|_IH_Project_C|Project[] findOr($id, \Closure|string|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Project|_IH_Project_C|Project[] findOrFail($id, array|string $columns = ['*'])
     * @method Project|_IH_Project_C|Project[] findOrNew($id, array|string $columns = ['*'])
     * @method Project findSole($id, array|string $columns = ['*'])
     * @method Project|null first(array|string $columns = ['*'])
     * @method Project firstOr(\Closure|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Project firstOrCreate(array $attributes = [], array|\Closure $values = [])
     * @method Project firstOrFail(array|string $columns = ['*'])
     * @method Project firstOrNew(array $attributes = [], array $values = [])
     * @method Project|null firstWhere(array|\Closure|Expression|string $column, $operator = null, $value = null, string $boolean = 'and')
     * @method Project forceCreate(array $attributes)
     * @method Project forceCreateQuietly(array $attributes = [])
     * @method _IH_Project_C|Project[] fromQuery(string $query, array $bindings = [])
     * @method _IH_Project_C|Project[] get(array|string $columns = ['*'])
     * @method Project getModel()
     * @method Project[] getModels(array|string $columns = ['*'])
     * @method _IH_Project_C|Project[] hydrate(array $items)
     * @method Project incrementOrCreate(array $attributes, string $column = 'count', float|int $default = 1, float|int $step = 1, array $extra = [])
     * @method _IH_Project_C|Project[] lazy(int $chunkSize = 1000)
     * @method _IH_Project_C|Project[] lazyById(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method _IH_Project_C|Project[] lazyByIdDesc(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method Project make(array $attributes = [])
     * @method Project newModelInstance(array $attributes = [])
     * @method LengthAwarePaginator|Project[]|_IH_Project_C paginate(\Closure|int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null, \Closure|int|null $total = null)
     * @method Project restoreOrCreate($attributes = [], $values = [])
     * @method Paginator|Project[]|_IH_Project_C simplePaginate(int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null)
     * @method Project sole(array|string $columns = ['*'])
     * @method Project updateOrCreate(array $attributes, array $values = [])
     */
    class _IH_Project_QB extends _BaseBuilder {}
    
    /**
     * @method Role getOrPut($key, \Closure $value)
     * @method Role|$this shift(int $count = 1)
     * @method Role firstOrFail(callable|string $key = null, $operator = null, $value = null)
     * @method Role|$this pop(int $count = 1)
     * @method Role|null pull(int|string $key, \Closure $default = null)
     * @method Role|null last(callable|null $callback = null, \Closure $default = null)
     * @method Role|$this random(callable|int|null $number = null, bool $preserveKeys = false)
     * @method Role sole(callable|null|string $key = null, $operator = null, $value = null)
     * @method Role|null get(int|null|string $key, \Closure $default = null)
     * @method Role|null first(callable|null $callback = null, \Closure $default = null)
     * @method Role|null firstWhere(callable|string $key, $operator = null, $value = null)
     * @method Role|null find($key, $default = null)
     * @method Role[] all()
     */
    class _IH_Role_C extends _BaseCollection {
        /**
         * @param int $size
         * @param bool $preserveKeys
         * @return Role[][]|Collection<_IH_Role_C>
         */
        public function chunk($size, $preserveKeys = true)
        {
            return [];
        }
    }
    
    /**
     * @method _IH_Role_QB whereId($value)
     * @method _IH_Role_QB whereName($value)
     * @method _IH_Role_QB whereLabel($value)
     * @method _IH_Role_QB whereDescription($value)
     * @method _IH_Role_QB whereCreatedAt($value)
     * @method _IH_Role_QB whereUpdatedAt($value)
     * @method Role create(array $attributes = [])
     * @method Role createOrFirst(array $attributes = [], array|\Closure $values = [])
     * @method Role createOrRestore($attributes = [], $values = [])
     * @method Role createQuietly(array $attributes = [])
     * @method _IH_Role_C|Role[] cursor()
     * @method Role[] eagerLoadRelations(array $models)
     * @method Role|null|_IH_Role_C|Role[] find($id, array|string $columns = ['*'])
     * @method _IH_Role_C|Role[] findMany(array|Arrayable $ids, array|string $columns = ['*'])
     * @method Role|_IH_Role_C|Role[] findOr($id, \Closure|string|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Role|_IH_Role_C|Role[] findOrFail($id, array|string $columns = ['*'])
     * @method Role|_IH_Role_C|Role[] findOrNew($id, array|string $columns = ['*'])
     * @method Role findSole($id, array|string $columns = ['*'])
     * @method Role|null first(array|string $columns = ['*'])
     * @method Role firstOr(\Closure|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Role firstOrCreate(array $attributes = [], array|\Closure $values = [])
     * @method Role firstOrFail(array|string $columns = ['*'])
     * @method Role firstOrNew(array $attributes = [], array $values = [])
     * @method Role|null firstWhere(array|\Closure|Expression|string $column, $operator = null, $value = null, string $boolean = 'and')
     * @method Role forceCreate(array $attributes)
     * @method Role forceCreateQuietly(array $attributes = [])
     * @method _IH_Role_C|Role[] fromQuery(string $query, array $bindings = [])
     * @method _IH_Role_C|Role[] get(array|string $columns = ['*'])
     * @method Role getModel()
     * @method Role[] getModels(array|string $columns = ['*'])
     * @method _IH_Role_C|Role[] hydrate(array $items)
     * @method Role incrementOrCreate(array $attributes, string $column = 'count', float|int $default = 1, float|int $step = 1, array $extra = [])
     * @method _IH_Role_C|Role[] lazy(int $chunkSize = 1000)
     * @method _IH_Role_C|Role[] lazyById(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method _IH_Role_C|Role[] lazyByIdDesc(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method Role make(array $attributes = [])
     * @method Role newModelInstance(array $attributes = [])
     * @method LengthAwarePaginator|Role[]|_IH_Role_C paginate(\Closure|int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null, \Closure|int|null $total = null)
     * @method Role restoreOrCreate($attributes = [], $values = [])
     * @method Paginator|Role[]|_IH_Role_C simplePaginate(int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null)
     * @method Role sole(array|string $columns = ['*'])
     * @method Role updateOrCreate(array $attributes, array $values = [])
     */
    class _IH_Role_QB extends _BaseBuilder {}
    
    /**
     * @method Team getOrPut($key, \Closure $value)
     * @method Team|$this shift(int $count = 1)
     * @method Team firstOrFail(callable|string $key = null, $operator = null, $value = null)
     * @method Team|$this pop(int $count = 1)
     * @method Team|null pull(int|string $key, \Closure $default = null)
     * @method Team|null last(callable|null $callback = null, \Closure $default = null)
     * @method Team|$this random(callable|int|null $number = null, bool $preserveKeys = false)
     * @method Team sole(callable|null|string $key = null, $operator = null, $value = null)
     * @method Team|null get(int|null|string $key, \Closure $default = null)
     * @method Team|null first(callable|null $callback = null, \Closure $default = null)
     * @method Team|null firstWhere(callable|string $key, $operator = null, $value = null)
     * @method Team|null find($key, $default = null)
     * @method Team[] all()
     */
    class _IH_Team_C extends _BaseCollection {
        /**
         * @param int $size
         * @param bool $preserveKeys
         * @return Team[][]|Collection<_IH_Team_C>
         */
        public function chunk($size, $preserveKeys = true)
        {
            return [];
        }
    }
    
    /**
     * @method _IH_Team_QB whereId($value)
     * @method _IH_Team_QB whereDepartmentId($value)
     * @method _IH_Team_QB whereName($value)
     * @method _IH_Team_QB whereFocus($value)
     * @method _IH_Team_QB whereCreatedAt($value)
     * @method _IH_Team_QB whereUpdatedAt($value)
     * @method Team create(array $attributes = [])
     * @method Team createOrFirst(array $attributes = [], array|\Closure $values = [])
     * @method Team createOrRestore($attributes = [], $values = [])
     * @method Team createQuietly(array $attributes = [])
     * @method _IH_Team_C|Team[] cursor()
     * @method Team[] eagerLoadRelations(array $models)
     * @method Team|null|_IH_Team_C|Team[] find($id, array|string $columns = ['*'])
     * @method _IH_Team_C|Team[] findMany(array|Arrayable $ids, array|string $columns = ['*'])
     * @method Team|_IH_Team_C|Team[] findOr($id, \Closure|string|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Team|_IH_Team_C|Team[] findOrFail($id, array|string $columns = ['*'])
     * @method Team|_IH_Team_C|Team[] findOrNew($id, array|string $columns = ['*'])
     * @method Team findSole($id, array|string $columns = ['*'])
     * @method Team|null first(array|string $columns = ['*'])
     * @method Team firstOr(\Closure|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Team firstOrCreate(array $attributes = [], array|\Closure $values = [])
     * @method Team firstOrFail(array|string $columns = ['*'])
     * @method Team firstOrNew(array $attributes = [], array $values = [])
     * @method Team|null firstWhere(array|\Closure|Expression|string $column, $operator = null, $value = null, string $boolean = 'and')
     * @method Team forceCreate(array $attributes)
     * @method Team forceCreateQuietly(array $attributes = [])
     * @method _IH_Team_C|Team[] fromQuery(string $query, array $bindings = [])
     * @method _IH_Team_C|Team[] get(array|string $columns = ['*'])
     * @method Team getModel()
     * @method Team[] getModels(array|string $columns = ['*'])
     * @method _IH_Team_C|Team[] hydrate(array $items)
     * @method Team incrementOrCreate(array $attributes, string $column = 'count', float|int $default = 1, float|int $step = 1, array $extra = [])
     * @method _IH_Team_C|Team[] lazy(int $chunkSize = 1000)
     * @method _IH_Team_C|Team[] lazyById(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method _IH_Team_C|Team[] lazyByIdDesc(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method Team make(array $attributes = [])
     * @method Team newModelInstance(array $attributes = [])
     * @method LengthAwarePaginator|Team[]|_IH_Team_C paginate(\Closure|int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null, \Closure|int|null $total = null)
     * @method Team restoreOrCreate($attributes = [], $values = [])
     * @method Paginator|Team[]|_IH_Team_C simplePaginate(int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null)
     * @method Team sole(array|string $columns = ['*'])
     * @method Team updateOrCreate(array $attributes, array $values = [])
     */
    class _IH_Team_QB extends _BaseBuilder {}
    
    /**
     * @method Timesheet getOrPut($key, \Closure $value)
     * @method Timesheet|$this shift(int $count = 1)
     * @method Timesheet firstOrFail(callable|string $key = null, $operator = null, $value = null)
     * @method Timesheet|$this pop(int $count = 1)
     * @method Timesheet|null pull(int|string $key, \Closure $default = null)
     * @method Timesheet|null last(callable|null $callback = null, \Closure $default = null)
     * @method Timesheet|$this random(callable|int|null $number = null, bool $preserveKeys = false)
     * @method Timesheet sole(callable|null|string $key = null, $operator = null, $value = null)
     * @method Timesheet|null get(int|null|string $key, \Closure $default = null)
     * @method Timesheet|null first(callable|null $callback = null, \Closure $default = null)
     * @method Timesheet|null firstWhere(callable|string $key, $operator = null, $value = null)
     * @method Timesheet|null find($key, $default = null)
     * @method Timesheet[] all()
     */
    class _IH_Timesheet_C extends _BaseCollection {
        /**
         * @param int $size
         * @param bool $preserveKeys
         * @return Timesheet[][]|Collection<_IH_Timesheet_C>
         */
        public function chunk($size, $preserveKeys = true)
        {
            return [];
        }
    }
    
    /**
     * @method _IH_Timesheet_QB whereId($value)
     * @method _IH_Timesheet_QB whereEmployeeId($value)
     * @method _IH_Timesheet_QB whereProjectId($value)
     * @method _IH_Timesheet_QB whereHours($value)
     * @method _IH_Timesheet_QB whereDescription($value)
     * @method _IH_Timesheet_QB whereBillable($value)
     * @method _IH_Timesheet_QB whereCreatedAt($value)
     * @method _IH_Timesheet_QB whereUpdatedAt($value)
     * @method Timesheet create(array $attributes = [])
     * @method Timesheet createOrFirst(array $attributes = [], array|\Closure $values = [])
     * @method Timesheet createOrRestore($attributes = [], $values = [])
     * @method Timesheet createQuietly(array $attributes = [])
     * @method _IH_Timesheet_C|Timesheet[] cursor()
     * @method Timesheet[] eagerLoadRelations(array $models)
     * @method Timesheet|null|_IH_Timesheet_C|Timesheet[] find($id, array|string $columns = ['*'])
     * @method _IH_Timesheet_C|Timesheet[] findMany(array|Arrayable $ids, array|string $columns = ['*'])
     * @method Timesheet|_IH_Timesheet_C|Timesheet[] findOr($id, \Closure|string|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Timesheet|_IH_Timesheet_C|Timesheet[] findOrFail($id, array|string $columns = ['*'])
     * @method Timesheet|_IH_Timesheet_C|Timesheet[] findOrNew($id, array|string $columns = ['*'])
     * @method Timesheet findSole($id, array|string $columns = ['*'])
     * @method Timesheet|null first(array|string $columns = ['*'])
     * @method Timesheet firstOr(\Closure|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method Timesheet firstOrCreate(array $attributes = [], array|\Closure $values = [])
     * @method Timesheet firstOrFail(array|string $columns = ['*'])
     * @method Timesheet firstOrNew(array $attributes = [], array $values = [])
     * @method Timesheet|null firstWhere(array|\Closure|Expression|string $column, $operator = null, $value = null, string $boolean = 'and')
     * @method Timesheet forceCreate(array $attributes)
     * @method Timesheet forceCreateQuietly(array $attributes = [])
     * @method _IH_Timesheet_C|Timesheet[] fromQuery(string $query, array $bindings = [])
     * @method _IH_Timesheet_C|Timesheet[] get(array|string $columns = ['*'])
     * @method Timesheet getModel()
     * @method Timesheet[] getModels(array|string $columns = ['*'])
     * @method _IH_Timesheet_C|Timesheet[] hydrate(array $items)
     * @method Timesheet incrementOrCreate(array $attributes, string $column = 'count', float|int $default = 1, float|int $step = 1, array $extra = [])
     * @method _IH_Timesheet_C|Timesheet[] lazy(int $chunkSize = 1000)
     * @method _IH_Timesheet_C|Timesheet[] lazyById(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method _IH_Timesheet_C|Timesheet[] lazyByIdDesc(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method Timesheet make(array $attributes = [])
     * @method Timesheet newModelInstance(array $attributes = [])
     * @method LengthAwarePaginator|Timesheet[]|_IH_Timesheet_C paginate(\Closure|int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null, \Closure|int|null $total = null)
     * @method Timesheet restoreOrCreate($attributes = [], $values = [])
     * @method Paginator|Timesheet[]|_IH_Timesheet_C simplePaginate(int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null)
     * @method Timesheet sole(array|string $columns = ['*'])
     * @method Timesheet updateOrCreate(array $attributes, array $values = [])
     */
    class _IH_Timesheet_QB extends _BaseBuilder {}
    
    /**
     * @method User getOrPut($key, \Closure $value)
     * @method User|$this shift(int $count = 1)
     * @method User firstOrFail(callable|string $key = null, $operator = null, $value = null)
     * @method User|$this pop(int $count = 1)
     * @method User|null pull(int|string $key, \Closure $default = null)
     * @method User|null last(callable|null $callback = null, \Closure $default = null)
     * @method User|$this random(callable|int|null $number = null, bool $preserveKeys = false)
     * @method User sole(callable|null|string $key = null, $operator = null, $value = null)
     * @method User|null get(int|null|string $key, \Closure $default = null)
     * @method User|null first(callable|null $callback = null, \Closure $default = null)
     * @method User|null firstWhere(callable|string $key, $operator = null, $value = null)
     * @method User|null find($key, $default = null)
     * @method User[] all()
     */
    class _IH_User_C extends _BaseCollection {
        /**
         * @param int $size
         * @param bool $preserveKeys
         * @return User[][]|Collection<_IH_User_C>
         */
        public function chunk($size, $preserveKeys = true)
        {
            return [];
        }
    }
    
    /**
     * @method _IH_User_QB whereId($value)
     * @method _IH_User_QB whereName($value)
     * @method _IH_User_QB whereEmail($value)
     * @method _IH_User_QB whereEmailVerifiedAt($value)
     * @method _IH_User_QB wherePassword($value)
     * @method _IH_User_QB whereRememberToken($value)
     * @method _IH_User_QB whereCreatedAt($value)
     * @method _IH_User_QB whereUpdatedAt($value)
     * @method User create(array $attributes = [])
     * @method User createOrFirst(array $attributes = [], array|\Closure $values = [])
     * @method User createOrRestore($attributes = [], $values = [])
     * @method User createQuietly(array $attributes = [])
     * @method _IH_User_C|User[] cursor()
     * @method User[] eagerLoadRelations(array $models)
     * @method User|null|_IH_User_C|User[] find($id, array|string $columns = ['*'])
     * @method _IH_User_C|User[] findMany(array|Arrayable $ids, array|string $columns = ['*'])
     * @method User|_IH_User_C|User[] findOr($id, \Closure|string|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method User|_IH_User_C|User[] findOrFail($id, array|string $columns = ['*'])
     * @method User|_IH_User_C|User[] findOrNew($id, array|string $columns = ['*'])
     * @method User findSole($id, array|string $columns = ['*'])
     * @method User|null first(array|string $columns = ['*'])
     * @method User firstOr(\Closure|string[] $columns = ['*'], \Closure|null $callback = null)
     * @method User firstOrCreate(array $attributes = [], array|\Closure $values = [])
     * @method User firstOrFail(array|string $columns = ['*'])
     * @method User firstOrNew(array $attributes = [], array $values = [])
     * @method User|null firstWhere(array|\Closure|Expression|string $column, $operator = null, $value = null, string $boolean = 'and')
     * @method User forceCreate(array $attributes)
     * @method User forceCreateQuietly(array $attributes = [])
     * @method _IH_User_C|User[] fromQuery(string $query, array $bindings = [])
     * @method _IH_User_C|User[] get(array|string $columns = ['*'])
     * @method User getModel()
     * @method User[] getModels(array|string $columns = ['*'])
     * @method _IH_User_C|User[] hydrate(array $items)
     * @method User incrementOrCreate(array $attributes, string $column = 'count', float|int $default = 1, float|int $step = 1, array $extra = [])
     * @method _IH_User_C|User[] lazy(int $chunkSize = 1000)
     * @method _IH_User_C|User[] lazyById(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method _IH_User_C|User[] lazyByIdDesc(int $chunkSize = 1000, null|string $column = null, null|string $alias = null)
     * @method User make(array $attributes = [])
     * @method User newModelInstance(array $attributes = [])
     * @method LengthAwarePaginator|User[]|_IH_User_C paginate(\Closure|int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null, \Closure|int|null $total = null)
     * @method User restoreOrCreate($attributes = [], $values = [])
     * @method Paginator|User[]|_IH_User_C simplePaginate(int|null $perPage = null, array|string $columns = ['*'], string $pageName = 'page', int|null $page = null)
     * @method User sole(array|string $columns = ['*'])
     * @method User updateOrCreate(array $attributes, array $values = [])
     */
    class _IH_User_QB extends _BaseBuilder {}
}