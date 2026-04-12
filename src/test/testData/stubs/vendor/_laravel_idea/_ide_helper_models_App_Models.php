<?php //2b91cc40721e21eba61ae0829754ae3bc87b8ea3b7ed5367520db777e16e9c08
/** @noinspection all */

namespace App\Models {

    use Database\Factories\UserFactory;
    use Illuminate\Database\Eloquent\Model;
    use Illuminate\Database\Eloquent\Relations\BelongsTo;
    use Illuminate\Database\Eloquent\Relations\BelongsToMany;
    use Illuminate\Database\Eloquent\Relations\HasMany;
    use Illuminate\Database\Eloquent\Relations\HasManyThrough;
    use Illuminate\Database\Eloquent\Relations\HasOne;
    use Illuminate\Database\Eloquent\Relations\MorphTo;
    use Illuminate\Database\Eloquent\Relations\MorphToMany;
    use Illuminate\Notifications\DatabaseNotification;
    use Illuminate\Notifications\DatabaseNotificationCollection;
    use Illuminate\Support\Carbon;
    use LaravelIdea\Helper\App\Models\_IH_Announcement_C;
    use LaravelIdea\Helper\App\Models\_IH_Announcement_QB;
    use LaravelIdea\Helper\App\Models\_IH_BudgetItem_C;
    use LaravelIdea\Helper\App\Models\_IH_BudgetItem_QB;
    use LaravelIdea\Helper\App\Models\_IH_Budget_C;
    use LaravelIdea\Helper\App\Models\_IH_Budget_QB;
    use LaravelIdea\Helper\App\Models\_IH_Contract_C;
    use LaravelIdea\Helper\App\Models\_IH_Contract_QB;
    use LaravelIdea\Helper\App\Models\_IH_Department_C;
    use LaravelIdea\Helper\App\Models\_IH_Department_QB;
    use LaravelIdea\Helper\App\Models\_IH_Desk_C;
    use LaravelIdea\Helper\App\Models\_IH_Desk_QB;
    use LaravelIdea\Helper\App\Models\_IH_EmployeeProject_C;
    use LaravelIdea\Helper\App\Models\_IH_EmployeeProject_QB;
    use LaravelIdea\Helper\App\Models\_IH_Employee_C;
    use LaravelIdea\Helper\App\Models\_IH_Employee_QB;
    use LaravelIdea\Helper\App\Models\_IH_Equipment_C;
    use LaravelIdea\Helper\App\Models\_IH_Equipment_QB;
    use LaravelIdea\Helper\App\Models\_IH_Expense_C;
    use LaravelIdea\Helper\App\Models\_IH_Expense_QB;
    use LaravelIdea\Helper\App\Models\_IH_LeaveRequest_C;
    use LaravelIdea\Helper\App\Models\_IH_LeaveRequest_QB;
    use LaravelIdea\Helper\App\Models\_IH_Location_C;
    use LaravelIdea\Helper\App\Models\_IH_Location_QB;
    use LaravelIdea\Helper\App\Models\_IH_Organization_C;
    use LaravelIdea\Helper\App\Models\_IH_Organization_QB;
    use LaravelIdea\Helper\App\Models\_IH_Policy_C;
    use LaravelIdea\Helper\App\Models\_IH_Policy_QB;
    use LaravelIdea\Helper\App\Models\_IH_Project_C;
    use LaravelIdea\Helper\App\Models\_IH_Project_QB;
    use LaravelIdea\Helper\App\Models\_IH_Role_C;
    use LaravelIdea\Helper\App\Models\_IH_Role_QB;
    use LaravelIdea\Helper\App\Models\_IH_Team_C;
    use LaravelIdea\Helper\App\Models\_IH_Team_QB;
    use LaravelIdea\Helper\App\Models\_IH_Timesheet_C;
    use LaravelIdea\Helper\App\Models\_IH_Timesheet_QB;
    use LaravelIdea\Helper\App\Models\_IH_User_C;
    use LaravelIdea\Helper\App\Models\_IH_User_QB;
    use LaravelIdea\Helper\Illuminate\Notifications\_IH_DatabaseNotification_QB;

    /**
     * @property int $id
     * @property int $organization_id
     * @property string $title
     * @property string|null $body
     * @property Carbon|null $published_at
     * @property bool $is_pinned
     * @property Carbon|null $created_at
     * @property Carbon|null $updated_at
     * @method static _IH_Announcement_QB onWriteConnection()
     * @method _IH_Announcement_QB newQuery()
     * @method static _IH_Announcement_QB on(null|string|\UnitEnum $connection = null)
     * @method static _IH_Announcement_QB query()
     * @method static _IH_Announcement_QB with(array|string $relations)
     * @method _IH_Announcement_QB newModelQuery()
     * @method false|int increment(string $column, float|int $amount = 1, array $extra = [])
     * @method false|int decrement(string $column, float|int $amount = 1, array $extra = [])
     * @method static _IH_Announcement_C|Announcement[] all($columns = ['*'])
     * @ownLinks organization_id,\App\Models\Organization,id
     * @mixin _IH_Announcement_QB
     */
    class Announcement extends Model {}

    /**
     * @property int $id
     * @property string $name
     * @property string|float $amount
     * @property string|null $period
     * @property Carbon|null $starts_at
     * @property Carbon|null $ends_at
     * @property Carbon|null $created_at
     * @property Carbon|null $updated_at
     * @method static _IH_Budget_QB onWriteConnection()
     * @method _IH_Budget_QB newQuery()
     * @method static _IH_Budget_QB on(null|string|\UnitEnum $connection = null)
     * @method static _IH_Budget_QB query()
     * @method static _IH_Budget_QB with(array|string $relations)
     * @method _IH_Budget_QB newModelQuery()
     * @method false|int increment(string $column, float|int $amount = 1, array $extra = [])
     * @method false|int decrement(string $column, float|int $amount = 1, array $extra = [])
     * @method static _IH_Budget_C|Budget[] all($columns = ['*'])
     * @foreignLinks id,\App\Models\BudgetItem,budget_id|id,\App\Models\Expense,budget_id
     * @mixin _IH_Budget_QB
     */
    class Budget extends Model {}

    /**
     * @property int $id
     * @property int $budget_id
     * @property string $name
     * @property string|null $category
     * @property string|float $amount
     * @property string|null $notes
     * @property Carbon|null $created_at
     * @property Carbon|null $updated_at
     * @method static _IH_BudgetItem_QB onWriteConnection()
     * @method _IH_BudgetItem_QB newQuery()
     * @method static _IH_BudgetItem_QB on(null|string|\UnitEnum $connection = null)
     * @method static _IH_BudgetItem_QB query()
     * @method static _IH_BudgetItem_QB with(array|string $relations)
     * @method _IH_BudgetItem_QB newModelQuery()
     * @method false|int increment(string $column, float|int $amount = 1, array $extra = [])
     * @method false|int decrement(string $column, float|int $amount = 1, array $extra = [])
     * @method static _IH_BudgetItem_C|BudgetItem[] all($columns = ['*'])
     * @ownLinks budget_id,\App\Models\Budget,id
     * @mixin _IH_BudgetItem_QB
     */
    class BudgetItem extends Model {}

    /**
     * @property int $id
     * @property int $employee_id
     * @property string $type
     * @property Carbon $start_date
     * @property Carbon|null $end_date
     * @property float|null|string $salary
     * @property string $currency
     * @property string|null $notes
     * @property Carbon|null $created_at
     * @property Carbon|null $updated_at
     * @property Employee $employee
     * @method BelongsTo|_IH_Employee_QB employee()
     * @method static _IH_Contract_QB onWriteConnection()
     * @method _IH_Contract_QB newQuery()
     * @method static _IH_Contract_QB on(null|string|\UnitEnum $connection = null)
     * @method static _IH_Contract_QB query()
     * @method static _IH_Contract_QB with(array|string $relations)
     * @method _IH_Contract_QB newModelQuery()
     * @method false|int increment(string $column, float|int $amount = 1, array $extra = [])
     * @method false|int decrement(string $column, float|int $amount = 1, array $extra = [])
     * @method static _IH_Contract_C|Contract[] all($columns = ['*'])
     * @ownLinks employee_id,\App\Models\Employee,id
     * @mixin _IH_Contract_QB
     */
    class Contract extends Model {}

    /**
     * @property int $id
     * @property int $organization_id
     * @property string $name
     * @property string|null $code
     * @property string|null $description
     * @property Carbon|null $created_at
     * @property Carbon|null $updated_at
     * @property Organization $organization
     * @method BelongsTo|_IH_Organization_QB organization()
     * @property _IH_Team_C|Team[] $teams
     * @property-read int $teams_count
     * @method HasMany|_IH_Team_QB teams()
     * @method static _IH_Department_QB onWriteConnection()
     * @method _IH_Department_QB newQuery()
     * @method static _IH_Department_QB on(null|string|\UnitEnum $connection = null)
     * @method static _IH_Department_QB query()
     * @method static _IH_Department_QB with(array|string $relations)
     * @method _IH_Department_QB newModelQuery()
     * @method false|int increment(string $column, float|int $amount = 1, array $extra = [])
     * @method false|int decrement(string $column, float|int $amount = 1, array $extra = [])
     * @method static _IH_Department_C|Department[] all($columns = ['*'])
     * @ownLinks organization_id,\App\Models\Organization,id
     * @foreignLinks id,\App\Models\Team,department_id
     * @mixin _IH_Department_QB
     */
    class Department extends Model {}

    /**
     * @property int $id
     * @property int $location_id
     * @property string $name
     * @property string|null $floor
     * @property bool $is_available
     * @property Carbon|null $created_at
     * @property Carbon|null $updated_at
     * @method static _IH_Desk_QB onWriteConnection()
     * @method _IH_Desk_QB newQuery()
     * @method static _IH_Desk_QB on(null|string|\UnitEnum $connection = null)
     * @method static _IH_Desk_QB query()
     * @method static _IH_Desk_QB with(array|string $relations)
     * @method _IH_Desk_QB newModelQuery()
     * @method false|int increment(string $column, float|int $amount = 1, array $extra = [])
     * @method false|int decrement(string $column, float|int $amount = 1, array $extra = [])
     * @method static _IH_Desk_C|Desk[] all($columns = ['*'])
     * @ownLinks location_id,\App\Models\Location,id
     * @mixin _IH_Desk_QB
     */
    class Desk extends Model {}

    /**
     * @property int $id
     * @property int $team_id
     * @property int|null $manager_id
     * @property string $first_name
     * @property string $last_name
     * @property string $email
     * @property string|null $phone
     * @property string|null $job_title
     * @property Carbon|null $hired_at
     * @property string $status
     * @property Carbon|null $created_at
     * @property Carbon|null $updated_at
     * @property Contract $contract
     * @method HasOne|_IH_Contract_QB contract()
     * @property _IH_Employee_C|Employee[] $directReports
     * @property-read int $direct_reports_count
     * @method HasMany|_IH_Employee_QB directReports()
     * @property _IH_Equipment_C|Equipment[] $equipment
     * @property-read int $equipment_count
     * @method MorphToMany|_IH_Equipment_QB equipment()
     * @property _IH_LeaveRequest_C|LeaveRequest[] $leaveRequests
     * @property-read int $leave_requests_count
     * @method HasMany|_IH_LeaveRequest_QB leaveRequests()
     * @property Employee|null $manager
     * @method BelongsTo|_IH_Employee_QB manager()
     * @property _IH_Project_C|Project[] $projects
     * @property-read int $projects_count
     * @method BelongsToMany|_IH_Project_QB projects()
     * @property _IH_Role_C|Role[] $roles
     * @property-read int $roles_count
     * @method BelongsToMany|_IH_Role_QB roles()
     * @property Team $team
     * @method BelongsTo|_IH_Team_QB team()
     * @property _IH_Timesheet_C|Timesheet[] $timesheets
     * @property-read int $timesheets_count
     * @method HasMany|_IH_Timesheet_QB timesheets()
     * @method static _IH_Employee_QB onWriteConnection()
     * @method _IH_Employee_QB newQuery()
     * @method static _IH_Employee_QB on(null|string|\UnitEnum $connection = null)
     * @method static _IH_Employee_QB query()
     * @method static _IH_Employee_QB with(array|string $relations)
     * @method _IH_Employee_QB newModelQuery()
     * @method false|int increment(string $column, float|int $amount = 1, array $extra = [])
     * @method false|int decrement(string $column, float|int $amount = 1, array $extra = [])
     * @method static _IH_Employee_C|Employee[] all($columns = ['*'])
     * @ownLinks team_id,\App\Models\Team,id|manager_id,\App\Models\Employee,id
     * @foreignLinks id,\App\Models\Employee,manager_id|id,\App\Models\Contract,employee_id|id,\App\Models\LeaveRequest,employee_id|id,\App\Models\Timesheet,employee_id|id,\App\Models\EmployeeProject,employee_id
     * @mixin _IH_Employee_QB
     */
    class Employee extends Model {}

    /**
     * @property int $id
     * @property int $employee_id
     * @property int $project_id
     * @property string|null $role_on_project
     * @property float|string $hours_allocated
     * @property Carbon|null $joined_at
     * @property Carbon|null $created_at
     * @property Carbon|null $updated_at
     * @property Employee $employee
     * @method BelongsTo|_IH_Employee_QB employee()
     * @property Project $project
     * @method BelongsTo|_IH_Project_QB project()
     * @method static _IH_EmployeeProject_QB onWriteConnection()
     * @method _IH_EmployeeProject_QB newQuery()
     * @method static _IH_EmployeeProject_QB on(null|string|\UnitEnum $connection = null)
     * @method static _IH_EmployeeProject_QB query()
     * @method static _IH_EmployeeProject_QB with(array|string $relations)
     * @method _IH_EmployeeProject_QB newModelQuery()
     * @method false|int increment(string $column, float|int $amount = 1, array $extra = [])
     * @method false|int decrement(string $column, float|int $amount = 1, array $extra = [])
     * @method static _IH_EmployeeProject_C|EmployeeProject[] all($columns = ['*'])
     * @ownLinks employee_id,\App\Models\Employee,id|project_id,\App\Models\Project,id
     * @mixin _IH_EmployeeProject_QB
     */
    class EmployeeProject extends Model {}

    /**
     * @property int $id
     * @property string $name
     * @property string|null $serial_number
     * @property string|null $category
     * @property string $status
     * @property int|null $assignable_id
     * @property string|null $assignable_type
     * @property Carbon|null $purchased_at
     * @property float|null|string $purchase_price
     * @property Carbon|null $created_at
     * @property Carbon|null $updated_at
     * @property Model $assignable
     * @method MorphTo assignable()
     * @method static _IH_Equipment_QB onWriteConnection()
     * @method _IH_Equipment_QB newQuery()
     * @method static _IH_Equipment_QB on(null|string|\UnitEnum $connection = null)
     * @method static _IH_Equipment_QB query()
     * @method static _IH_Equipment_QB with(array|string $relations)
     * @method _IH_Equipment_QB newModelQuery()
     * @method false|int increment(string $column, float|int $amount = 1, array $extra = [])
     * @method false|int decrement(string $column, float|int $amount = 1, array $extra = [])
     * @method static _IH_Equipment_C|Equipment[] all($columns = ['*'])
     * @mixin _IH_Equipment_QB
     */
    class Equipment extends Model {}

    /**
     * @property int $id
     * @property int $budget_id
     * @property string $description
     * @property string|float $amount
     * @property Carbon $incurred_at
     * @property string|null $receipt_url
     * @property Carbon|null $created_at
     * @property Carbon|null $updated_at
     * @method static _IH_Expense_QB onWriteConnection()
     * @method _IH_Expense_QB newQuery()
     * @method static _IH_Expense_QB on(null|string|\UnitEnum $connection = null)
     * @method static _IH_Expense_QB query()
     * @method static _IH_Expense_QB with(array|string $relations)
     * @method _IH_Expense_QB newModelQuery()
     * @method false|int increment(string $column, float|int $amount = 1, array $extra = [])
     * @method false|int decrement(string $column, float|int $amount = 1, array $extra = [])
     * @method static _IH_Expense_C|Expense[] all($columns = ['*'])
     * @ownLinks budget_id,\App\Models\Budget,id
     * @mixin _IH_Expense_QB
     */
    class Expense extends Model {}

    /**
     * @property int $id
     * @property int $employee_id
     * @property string $type
     * @property Carbon $starts_at
     * @property Carbon $ends_at
     * @property string|null $reason
     * @property string $status
     * @property Carbon|null $created_at
     * @property Carbon|null $updated_at
     * @property Employee $employee
     * @method BelongsTo|_IH_Employee_QB employee()
     * @method static _IH_LeaveRequest_QB onWriteConnection()
     * @method _IH_LeaveRequest_QB newQuery()
     * @method static _IH_LeaveRequest_QB on(null|string|\UnitEnum $connection = null)
     * @method static _IH_LeaveRequest_QB query()
     * @method static _IH_LeaveRequest_QB with(array|string $relations)
     * @method _IH_LeaveRequest_QB newModelQuery()
     * @method false|int increment(string $column, float|int $amount = 1, array $extra = [])
     * @method false|int decrement(string $column, float|int $amount = 1, array $extra = [])
     * @method static _IH_LeaveRequest_C|LeaveRequest[] all($columns = ['*'])
     * @ownLinks employee_id,\App\Models\Employee,id
     * @mixin _IH_LeaveRequest_QB
     */
    class LeaveRequest extends Model {}

    /**
     * @property int $id
     * @property int $organization_id
     * @property string $name
     * @property string|null $city
     * @property string|null $country
     * @property string|null $address
     * @property bool $is_headquarters
     * @property Carbon|null $created_at
     * @property Carbon|null $updated_at
     * @method static _IH_Location_QB onWriteConnection()
     * @method _IH_Location_QB newQuery()
     * @method static _IH_Location_QB on(null|string|\UnitEnum $connection = null)
     * @method static _IH_Location_QB query()
     * @method static _IH_Location_QB with(array|string $relations)
     * @method _IH_Location_QB newModelQuery()
     * @method false|int increment(string $column, float|int $amount = 1, array $extra = [])
     * @method false|int decrement(string $column, float|int $amount = 1, array $extra = [])
     * @method static _IH_Location_C|Location[] all($columns = ['*'])
     * @ownLinks organization_id,\App\Models\Organization,id
     * @foreignLinks id,\App\Models\Desk,location_id
     * @mixin _IH_Location_QB
     */
    class Location extends Model {}

    /**
     * @property int $id
     * @property string $name
     * @property string $slug
     * @property string|null $industry
     * @property string|null $website
     * @property string|null $description
     * @property bool $is_active
     * @property Carbon|null $created_at
     * @property Carbon|null $updated_at
     * @property _IH_Department_C|Department[] $departments
     * @property-read int $departments_count
     * @method HasMany|_IH_Department_QB departments()
     * @property _IH_Team_C|Team[] $teams
     * @property-read int $teams_count
     * @method HasManyThrough|_IH_Team_QB teams()
     * @method static _IH_Organization_QB onWriteConnection()
     * @method _IH_Organization_QB newQuery()
     * @method static _IH_Organization_QB on(null|string|\UnitEnum $connection = null)
     * @method static _IH_Organization_QB query()
     * @method static _IH_Organization_QB with(array|string $relations)
     * @method _IH_Organization_QB newModelQuery()
     * @method false|int increment(string $column, float|int $amount = 1, array $extra = [])
     * @method false|int decrement(string $column, float|int $amount = 1, array $extra = [])
     * @method static _IH_Organization_C|Organization[] all($columns = ['*'])
     * @foreignLinks id,\App\Models\Department,organization_id|id,\App\Models\Location,organization_id|id,\App\Models\Policy,organization_id|id,\App\Models\Announcement,organization_id
     * @mixin _IH_Organization_QB
     */
    class Organization extends Model {}

    /**
     * @property int $id
     * @property int $organization_id
     * @property string $title
     * @property string|null $category
     * @property string|null $content
     * @property Carbon|null $effective_date
     * @property Carbon|null $created_at
     * @property Carbon|null $updated_at
     * @method static _IH_Policy_QB onWriteConnection()
     * @method _IH_Policy_QB newQuery()
     * @method static _IH_Policy_QB on(null|string|\UnitEnum $connection = null)
     * @method static _IH_Policy_QB query()
     * @method static _IH_Policy_QB with(array|string $relations)
     * @method _IH_Policy_QB newModelQuery()
     * @method false|int increment(string $column, float|int $amount = 1, array $extra = [])
     * @method false|int decrement(string $column, float|int $amount = 1, array $extra = [])
     * @method static _IH_Policy_C|Policy[] all($columns = ['*'])
     * @ownLinks organization_id,\App\Models\Organization,id
     * @mixin _IH_Policy_QB
     */
    class Policy extends Model {}

    /**
     * @property int $id
     * @property string $name
     * @property string $code
     * @property string|null $description
     * @property string $status
     * @property Carbon|null $starts_at
     * @property Carbon|null $ends_at
     * @property float|null|string $budget
     * @property Carbon|null $created_at
     * @property Carbon|null $updated_at
     * @property _IH_Employee_C|Employee[] $employees
     * @property-read int $employees_count
     * @method BelongsToMany|_IH_Employee_QB employees()
     * @property _IH_Team_C|Team[] $teams
     * @property-read int $teams_count
     * @method BelongsToMany|_IH_Team_QB teams()
     * @property _IH_Timesheet_C|Timesheet[] $timesheets
     * @property-read int $timesheets_count
     * @method HasMany|_IH_Timesheet_QB timesheets()
     * @method static _IH_Project_QB onWriteConnection()
     * @method _IH_Project_QB newQuery()
     * @method static _IH_Project_QB on(null|string|\UnitEnum $connection = null)
     * @method static _IH_Project_QB query()
     * @method static _IH_Project_QB with(array|string $relations)
     * @method _IH_Project_QB newModelQuery()
     * @method false|int increment(string $column, float|int $amount = 1, array $extra = [])
     * @method false|int decrement(string $column, float|int $amount = 1, array $extra = [])
     * @method static _IH_Project_C|Project[] all($columns = ['*'])
     * @foreignLinks id,\App\Models\Timesheet,project_id|id,\App\Models\EmployeeProject,project_id
     * @mixin _IH_Project_QB
     */
    class Project extends Model {}

    /**
     * @property int $id
     * @property string $name
     * @property string $label
     * @property string|null $description
     * @property Carbon|null $created_at
     * @property Carbon|null $updated_at
     * @property _IH_Employee_C|Employee[] $employees
     * @property-read int $employees_count
     * @method BelongsToMany|_IH_Employee_QB employees()
     * @method static _IH_Role_QB onWriteConnection()
     * @method _IH_Role_QB newQuery()
     * @method static _IH_Role_QB on(null|string|\UnitEnum $connection = null)
     * @method static _IH_Role_QB query()
     * @method static _IH_Role_QB with(array|string $relations)
     * @method _IH_Role_QB newModelQuery()
     * @method false|int increment(string $column, float|int $amount = 1, array $extra = [])
     * @method false|int decrement(string $column, float|int $amount = 1, array $extra = [])
     * @method static _IH_Role_C|Role[] all($columns = ['*'])
     * @foreignLinks
     * @mixin _IH_Role_QB
     */
    class Role extends Model {}

    /**
     * @property int $id
     * @property int $department_id
     * @property string $name
     * @property string|null $focus
     * @property Carbon|null $created_at
     * @property Carbon|null $updated_at
     * @property Department $department
     * @method BelongsTo|_IH_Department_QB department()
     * @property _IH_Employee_C|Employee[] $employees
     * @property-read int $employees_count
     * @method HasMany|_IH_Employee_QB employees()
     * @property _IH_Project_C|Project[] $projects
     * @property-read int $projects_count
     * @method BelongsToMany|_IH_Project_QB projects()
     * @method static _IH_Team_QB onWriteConnection()
     * @method _IH_Team_QB newQuery()
     * @method static _IH_Team_QB on(null|string|\UnitEnum $connection = null)
     * @method static _IH_Team_QB query()
     * @method static _IH_Team_QB with(array|string $relations)
     * @method _IH_Team_QB newModelQuery()
     * @method false|int increment(string $column, float|int $amount = 1, array $extra = [])
     * @method false|int decrement(string $column, float|int $amount = 1, array $extra = [])
     * @method static _IH_Team_C|Team[] all($columns = ['*'])
     * @ownLinks department_id,\App\Models\Department,id
     * @foreignLinks id,\App\Models\Employee,team_id
     * @mixin _IH_Team_QB
     */
    class Team extends Model {}

    /**
     * @property int $id
     * @property int $employee_id
     * @property int $project_id
     * @property Carbon $date
     * @property float|string $hours
     * @property string|null $description
     * @property bool $billable
     * @property Carbon|null $created_at
     * @property Carbon|null $updated_at
     * @property Employee $employee
     * @method BelongsTo|_IH_Employee_QB employee()
     * @property Project $project
     * @method BelongsTo|_IH_Project_QB project()
     * @method static _IH_Timesheet_QB onWriteConnection()
     * @method _IH_Timesheet_QB newQuery()
     * @method static _IH_Timesheet_QB on(null|string|\UnitEnum $connection = null)
     * @method static _IH_Timesheet_QB query()
     * @method static _IH_Timesheet_QB with(array|string $relations)
     * @method _IH_Timesheet_QB newModelQuery()
     * @method false|int increment(string $column, float|int $amount = 1, array $extra = [])
     * @method false|int decrement(string $column, float|int $amount = 1, array $extra = [])
     * @method static _IH_Timesheet_C|Timesheet[] all($columns = ['*'])
     * @ownLinks employee_id,\App\Models\Employee,id|project_id,\App\Models\Project,id
     * @mixin _IH_Timesheet_QB
     */
    class Timesheet extends Model {}

    /**
     * @property int $id
     * @property string $name
     * @property string $email
     * @property Carbon|null $email_verified_at
     * @property mixed $password
     * @property string|null $remember_token
     * @property Carbon|null $created_at
     * @property Carbon|null $updated_at
     * @property DatabaseNotificationCollection|DatabaseNotification[] $notifications
     * @property-read int $notifications_count
     * @method MorphToMany|_IH_DatabaseNotification_QB notifications()
     * @property DatabaseNotificationCollection|DatabaseNotification[] $readNotifications
     * @property-read int $read_notifications_count
     * @method MorphToMany|_IH_DatabaseNotification_QB readNotifications()
     * @property DatabaseNotificationCollection|DatabaseNotification[] $unreadNotifications
     * @property-read int $unread_notifications_count
     * @method MorphToMany|_IH_DatabaseNotification_QB unreadNotifications()
     * @method static _IH_User_QB onWriteConnection()
     * @method _IH_User_QB newQuery()
     * @method static _IH_User_QB on(null|string|\UnitEnum $connection = null)
     * @method static _IH_User_QB query()
     * @method static _IH_User_QB with(array|string $relations)
     * @method _IH_User_QB newModelQuery()
     * @method false|int increment(string $column, float|int $amount = 1, array $extra = [])
     * @method false|int decrement(string $column, float|int $amount = 1, array $extra = [])
     * @method static _IH_User_C|User[] all($columns = ['*'])
     * @foreignLinks
     * @mixin _IH_User_QB
     * @method static UserFactory factory(callable|int|mixed[]|null $count = null, callable|mixed[] $state = [])
     */
    class User extends Model {}
}
